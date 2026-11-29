package com.payflow.payflow.dto;

public record AuthResponse(
        String accessToken,
        String tokenType,
        long expiresIn
) {
}