package com.example.biblioteca.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AuthRequest(
        @NotBlank(message = "Informe o usuário") String username,
        @NotBlank(message = "Informe a senha") @Size(min = 4, message = "A senha deve ter ao menos 4 caracteres") String password) {
}
