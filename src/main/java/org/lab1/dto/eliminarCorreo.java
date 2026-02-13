package org.lab1.dto;

import jakarta.validation.constraints.NotBlank;

public class eliminarCorreo {
        @NotBlank(message = "Debe indicar el motivo de eliminación")
    public String motivo;
}
