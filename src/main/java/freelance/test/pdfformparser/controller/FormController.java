package freelance.test.pdfformparser.controller;

import freelance.test.pdfformparser.request.ParseFileDTO;
import freelance.test.pdfformparser.response.FormResponseDTO;
import freelance.test.pdfformparser.service.PdfFieldExtractorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/forms")
public class FormController extends BaseController {

    private final PdfFieldExtractorService pdfService;

    public FormController(PdfFieldExtractorService pdfService) {
        this.pdfService = pdfService;
    }

    @PostMapping("/extract-data")
    public ResponseEntity<?> extractData(
            @Validated @ModelAttribute ParseFileDTO body,
            @RequestParam MultipartFile file) {
        try {
            FormResponseDTO response =
                    pdfService.extractFieldsFromPdf(file, body.getUserId(), body.getDocumentTitle());
            return sendSuccessResponse("Extraction réussie", response);
        } catch (IllegalArgumentException e) {
            return sendErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (IOException e) {
            return sendErrorResponse("Erreur lors du traitement du fichier PDF.", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
