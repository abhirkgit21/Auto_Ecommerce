package in.Abhi.service.AuthService;

import in.Abhi.dto.ResetPasswordDto.ResetPasswordDTo;
import in.Abhi.dto.logindto.LoginDto;
import in.Abhi.dto.registerdto.RegisterDTO;
import org.springframework.stereotype.Service;

@Service
public interface AuthService {

    String register(RegisterDTO dto);

    String login(LoginDto dto);

    String forgotPassword(String email);

    String resetPassword(ResetPasswordDTo dto);
}
