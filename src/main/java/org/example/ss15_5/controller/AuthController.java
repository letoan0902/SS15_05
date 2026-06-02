package org.example.ss15_5.controller;

import org.example.ss15_5.dto.AuthRequest;
import org.example.ss15_5.dto.AuthResponse;
import org.example.ss15_5.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody AuthRequest request) {
        if (isInvalid(request)) {
            return ResponseEntity.badRequest().body(new AuthResponse("Username va password khong duoc de trong", null));
        }

        boolean created = authService.register(request.username(), request.password());

        if (!created) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(new AuthResponse("Username da ton tai", request.username()));
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new AuthResponse("Dang ky thanh cong", request.username()));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        if (isInvalid(request) || !authService.login(request.username(), request.password())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new AuthResponse("Sai username hoac password", null));
        }

        return ResponseEntity.ok(new AuthResponse("Dang nhap thanh cong", request.username()));
    }

    private boolean isInvalid(AuthRequest request) {
        return request == null
                || !StringUtils.hasText(request.username())
                || !StringUtils.hasText(request.password());
    }
}
