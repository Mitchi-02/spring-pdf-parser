package freelance.test.pdfformparser.service;

import freelance.test.pdfformparser.response.FieldDTO;
import freelance.test.pdfformparser.response.FieldPositionDTO;
import freelance.test.pdfformparser.response.FormResponseDTO;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDField;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class PdfFieldExtractorService {

    private final StorageService storageService;

    @Value("${storage.base.url}")
    private String baseUrl;

    public PdfFieldExtractorService(StorageService storageService) {
        this.storageService = storageService;
    }

    public FormResponseDTO extractFieldsFromPdf(MultipartFile file, int userId, String documentTitle) throws IOException {
        if (file.isEmpty() || !"application/pdf".equals(file.getContentType())) {
            throw new IllegalArgumentException("Fichier non valide. Veuillez fournir un PDF.");
        }

        try (PDDocument document = Loader.loadPDF(file.getBytes())) {
            PDAcroForm form = document.getDocumentCatalog().getAcroForm();
            if (form == null || form.getFields().isEmpty()) {
                throw new IllegalArgumentException("Le document PDF ne contient aucun champ remplissable.");
            }

            String filename = storageService.save(file);
            String documentUrl = baseUrl + "/" + filename;

            FormResponseDTO response = new FormResponseDTO();
            response.setOwnerId(userId);
            response.setOwnerFormName(documentTitle);
            response.setOwnerFormNumber("001");
            response.setDocumentId("DOC" + System.currentTimeMillis());
            response.setDocumentUrl(documentUrl);
            response.setFormKeldateName("Formulaire soumis par l'utilisateur");
            response.setFormId("FORM" + System.currentTimeMillis());
            response.setIsAnOfficialForm(true);

            List<FieldDTO> fieldList = new ArrayList<>();
            int order = 1;
            for (PDField field : form.getFields()) {
                FieldDTO fieldDTO = mapField(field, order++);
                fieldList.add(fieldDTO);
            }
            response.setFields(fieldList);
            return response;
        }
    }

    private FieldDTO mapField(PDField field, int order) {
        PDRectangle rect = field.getWidgets().get(0).getRectangle();
        FieldPositionDTO position = new FieldPositionDTO();
        position.setStartX((int) rect.getLowerLeftX());
        position.setStartY((int) rect.getLowerLeftY());
        position.setWidth((int) rect.getWidth());
        position.setHeight((int) rect.getHeight());

        FieldDTO fieldDTO = new FieldDTO();
        fieldDTO.setFieldOrder(order);
        fieldDTO.setFieldName(field.getPartialName());
        fieldDTO.setFieldType(determineFieldType(field));
        fieldDTO.setFieldPositionInThePage(position);
        return fieldDTO;
    }

    private String determineFieldType(PDField field) {
        String fieldType = field.getFieldType();
        if (fieldType == null) {
            return "text";
        }
        return switch (fieldType) {
            case "Ch" -> "choice";
            case "Btn" -> {
                if (field.getValueAsString() != null && field.getValueAsString().equals("/Yes")) {
                    yield "checkbox";
                }
                yield "button";
            }
            case "Sig" -> "signature";
            default -> "text";
        };
    }
}
