package com.agata.routinecare.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;

public class UpdateUserDTO {

    @Schema(description = "User name",
            example = "Mary")
    private String name;

    @Schema(description = "User email",
            example = "user@gmail.com")
    @Email(message = "Invalid email")
    private String email;

    @Schema(description = "User password")
    private String password;
    public UpdateUserDTO() {
    }

    public UpdateUserDTO(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
