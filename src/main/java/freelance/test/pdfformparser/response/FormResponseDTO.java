package freelance.test.pdfformparser.response;

import lombok.Data;
import java.util.List;

@Data
public class FormResponseDTO {
    private Integer ownerId;
    private String ownerFormName;
    private String ownerFormNumber;
    private String documentId;
    private String documentUrl;
    private String formKeldateName;
    private String formId;
    private Boolean isAnOfficialForm;
    private List<FieldDTO> fields;
}
