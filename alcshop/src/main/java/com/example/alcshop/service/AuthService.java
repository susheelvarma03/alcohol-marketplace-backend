package com.example.alcshop.service;

import com.example.alcshop.auth.JwtResponse;
import com.example.alcshop.auth.LoginRequest;
import com.example.alcshop.auth.SignupRequest;
import com.example.alcshop.config.JwtUtils;
import com.example.alcshop.model.Role;
import com.example.alcshop.model.User;
import com.example.alcshop.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder encoder;
    private final JwtUtils jwtUtils;

    public void signup(SignupRequest req) {
        if (userRepository.existsByEmail(req.getEmail())) {
            throw new IllegalArgumentException("Email already in use");
        }
        Role role = Boolean.TRUE.equals(req.getIsAdmin()) ? Role.ROLE_ADMIN : Role.ROLE_USER;
        User u = User.builder()
                .email(req.getEmail())
                .password(encoder.encode(req.getPassword()))
                .fullName(req.getFullName())
                .role(role)
                .build();
        userRepository.save(u);
    }

    public JwtResponse signin(LoginRequest req) {
        User u = userRepository.findByEmail(req.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));

        if (!encoder.matches(req.getPassword(), u.getPassword())) {
            throw new IllegalArgumentException("Invalid credentials");
        }
        String token = jwtUtils.generateToken(
                u.getEmail(),
                Map.of("role", u.getRole().name(), "fullName", u.getFullName())
        );
        return new JwtResponse(token, u.getRole().name(), u.getFullName(), u.getEmail());
    }

    public User profile(String email) {
        return userRepository.findByEmail(email).orElseThrow();
    }
}
