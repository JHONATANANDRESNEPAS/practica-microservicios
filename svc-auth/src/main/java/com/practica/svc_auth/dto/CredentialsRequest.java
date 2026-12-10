package com.practica.svc_auth.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CredentialsRequest {

    @NotBlank(message = "El usuario es obligatorio")
    private String username;

    @NotBlank(message = "La contrasenia es obligatoria")
    @Size(min = 6, message = "Minimo 6 caracteres")
    private String password;
}