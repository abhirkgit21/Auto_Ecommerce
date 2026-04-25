package in.Abhi.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstname;
    private String lastname;

    @Column(unique = true)
    private String email;

    private String phone;
    private String zipcode;

    private String password;

    private String resetToken;

    public User() {//def constructor

    }

    public User(Long id, String firstname, String lastname, String email, String phone, String zipcode, String password, String resetToken) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
        this.phone = phone;
        this.zipcode = zipcode;
        this.password = password;
        this.resetToken = resetToken;
    }

}
