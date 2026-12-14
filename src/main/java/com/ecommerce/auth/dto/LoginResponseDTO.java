package com.ecommerce.auth.dto;

public class LoginResponseDTO {

    private String token;
    private String type = "Bearer";

    public LoginResponseDTO(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }

    public String getType() {
        return type;
    }
}