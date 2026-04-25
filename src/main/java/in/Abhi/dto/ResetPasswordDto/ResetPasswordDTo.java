package in.Abhi.dto.ResetPasswordDto;

import lombok.Data;

@Data
public class ResetPasswordDTo {

    private String token;
    private String newPassword;
}
