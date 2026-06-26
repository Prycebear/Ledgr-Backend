package com.example.ledgrbackend.dto;

public record RegisterRequest(String username,
                              String email,
                              String password) {
}
