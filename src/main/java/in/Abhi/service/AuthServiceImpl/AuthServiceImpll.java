package in.Abhi.service.AuthServiceImpl;

import in.Abhi.dto.ResetPasswordDto.ResetPasswordDTo;
import in.Abhi.dto.logindto.LoginDto;
import in.Abhi.dto.registerdto.RegisterDTO;
import in.Abhi.entity.User;
import in.Abhi.repo.userRepo.UserRepo;
import in.Abhi.service.AuthService.AuthService;
import in.Abhi.service.emailService.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.*;

@Service
@RequiredArgsConstructor
public class AuthServiceImpll implements AuthService {

    private final UserRepo repo;
    private final PasswordEncoder encoder;
    private final EmailService emailService;

    @Override
    public String register(RegisterDTO dto) {

        if (repo.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setFirstname(dto.getFirstName());
        user.setLastname(dto.getLastName());
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());
        user.setZipcode(dto.getZipCode());
        user.setPassword(encoder.encode(dto.getPassword()));

        repo.save(user);

        return "Account created successfully";
    }

    @Override
    public String login(LoginDto dto) {

        User user = repo.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!encoder.matches(dto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return "Login successful: " + user.getEmail();
    }

    @Override
    public String forgotPassword(String email) {

        User user = repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = java.util.UUID.randomUUID().toString();
        user.setResetToken(token);

        repo.save(user);

        String message = "Your reset token is: " + token;

        emailService.sendEmail(
                email,
                "Password Reset Verification",
                message
        );

        return "Verification email sent to: " + email;
    }

    @Override
    public String resetPassword(ResetPasswordDTo dto) {

        User user = repo.findByResetToken(dto.getToken())
                .orElseThrow(() -> new RuntimeException("Invalid token"));

        user.setPassword(encoder.encode(dto.getNewPassword()));
        user.setResetToken(null);

        repo.save(user);

        return "Password reset successful";
    }
}