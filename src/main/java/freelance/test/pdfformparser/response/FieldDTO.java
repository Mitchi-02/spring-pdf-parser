package freelance.test.pdfformparser.response;

import lombok.Data;

@Data
public class FieldDTO {
    private Integer fieldOrder;
    private String fieldName;
    private String fieldType;
    private FieldPositionDTO fieldPositionInThePage;
}
