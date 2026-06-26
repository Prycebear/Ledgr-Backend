package com.example.ledgrbackend.dto;

import com.example.ledgrbackend.model.User;

import java.util.Set;

public record AuthResponse(
        Long id,
        String username,
        String email,
        Set<User.Permission> permissions,
        String token

) {}
