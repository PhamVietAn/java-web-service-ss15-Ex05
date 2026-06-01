package rikkei.edu.ex05.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import rikkei.edu.ex05.model.dto.AuthResponseDTO;
import rikkei.edu.ex05.model.dto.LoginRequestDTO;
import rikkei.edu.ex05.model.dto.RegisterRequestDTO;
import rikkei.edu.ex05.model.entity.AppUser;
import rikkei.edu.ex05.repository.UserRepository;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponseDTO> register(@RequestBody RegisterRequestDTO request) {
        if (request.getUsername() == null || request.getUsername().isBlank()
                || request.getPassword() == null || request.getPassword().isBlank()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(new AuthResponseDTO(400, "Username và password không được để trống", null));
        }

        if (userRepository.existsByUsername(request.getUsername())) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(new AuthResponseDTO(409, "Username đã tồn tại", request.getUsername()));
        }

        String encodedPassword = passwordEncoder.encode(request.getPassword());

        AppUser user = new AppUser(
                request.getUsername(),
                encodedPassword
        );

        userRepository.save(user);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new AuthResponseDTO(201, "Đăng ký thành công", user.getUsername()));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody LoginRequestDTO request) {
        if (request.getUsername() == null || request.getUsername().isBlank()
                || request.getPassword() == null || request.getPassword().isBlank()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(new AuthResponseDTO(400, "Username và password không được để trống", null));
        }

        return userRepository.findByUsername(request.getUsername())
                .filter(user -> passwordEncoder.matches(request.getPassword(), user.getPassword()))
                .map(user -> ResponseEntity
                        .ok(new AuthResponseDTO(200, "Đăng nhập thành công", user.getUsername())))
                .orElseGet(() -> ResponseEntity
                        .status(HttpStatus.UNAUTHORIZED)
                        .body(new AuthResponseDTO(401, "Sai username hoặc password", request.getUsername())));
    }
}