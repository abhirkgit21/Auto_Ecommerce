package in.Abhi.dto.registerdto;

import lombok.Data;

@Data
public class RegisterDTO {

    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String zipCode;
    private String password;

}
