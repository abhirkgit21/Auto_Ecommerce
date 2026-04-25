package in.Abhi.controller;

import in.Abhi.dto.ResetPasswordDto.ResetPasswordDTo;
import in.Abhi.dto.logindto.LoginDto;
import in.Abhi.dto.registerdto.RegisterDTO;
import in.Abhi.service.AuthService.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService service; // ✅ MUST be final

    // ❌ remove your manual constructor completely

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterDTO dto) {
        return ResponseEntity.ok(service.register(dto));
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginDto dto) {
        return service.login(dto);
    }

    @PostMapping("/forgot")
    public String forgot(@RequestParam String email) {
        return service.forgotPassword(email);
    }

    @PostMapping("/reset")
    public String reset(@RequestBody ResetPasswordDTo dto) {
        return service.resetPassword(dto);
    }
}