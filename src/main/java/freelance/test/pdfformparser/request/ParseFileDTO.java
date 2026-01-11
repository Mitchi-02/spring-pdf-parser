package freelance.test.pdfformparser.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ParseFileDTO {
    @NotNull(message = "L'identifiant utilisateur est obligatoire")
    private Integer userId;

    @NotBlank(message = "Le titre du document est obligatoire")
    private String documentTitle;
}
