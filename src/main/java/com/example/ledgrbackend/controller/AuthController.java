package com.example.ledgrbackend.controller;

import com.example.ledgrbackend.dto.AuthResponse;
import com.example.ledgrbackend.dto.LoginRequest;
import com.example.ledgrbackend.dto.RegisterRequest;
import com.example.ledgrbackend.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
