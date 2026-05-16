package com.soumith.notesapp.core.resp;

public class AuthResponse {

    private String email;

    private String message;

    private String token;

    public AuthResponse(String email, String message, String token) {
        this.email = email;
        this.message = message;
        this.token = token;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}