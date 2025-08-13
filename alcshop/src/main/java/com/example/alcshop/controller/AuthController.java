package com.example.alcshop.controller;

import com.example.alcshop.auth.LoginRequest;
import com.example.alcshop.auth.SignupRequest;
import com.example.alcshop.auth.JwtResponse;
import com.example.alcshop.model.User;
import com.example.alcshop.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<Void> signup(@Valid @RequestBody SignupRequest req) {
        authService.signup(req);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/signin")
    public ResponseEntity<JwtResponse> signin(@Valid @RequestBody LoginRequest req) {
        return ResponseEntity.ok(authService.signin(req));
    }

    @GetMapping("/me")
    public ResponseEntity<User> me(Authentication auth) {
        return ResponseEntity.ok(authService.profile(auth.getName()));
    }
}
