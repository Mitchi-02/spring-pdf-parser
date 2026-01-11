package freelance.test.pdfformparser.response;

import lombok.Data;

@Data
public class FieldPositionDTO {
    private Integer startX;
    private Integer startY;
    private Integer width;
    private Integer height;
}