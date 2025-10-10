package com.example.crud_api.dto;

import lombok.Data;

@Data
public class AuthenticationResponse {
    private final String jwt;
    private final String userId;

    public AuthenticationResponse(String jwt, String userId) {
        this.jwt = jwt;
        this.userId = userId;
    }
}
