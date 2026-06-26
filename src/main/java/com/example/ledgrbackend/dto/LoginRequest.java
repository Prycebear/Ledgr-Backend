package com.example.ledgrbackend.dto;

public record LoginRequest(
        String usernameOrEmail,
        String password
) {
}
