package com.practica.svc_orders.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class OrderRequest {
    @NotBlank(message = "La descripcion es obligatorio")
    private String description;

    @NotBlank(message = "El usuario es obligatorio")
    private String userId;
}
