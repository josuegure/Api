package org.lab1.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class enviarCorreo{

    @Email(message = "Debe ser un correo válido")
    @NotBlank(message = "Remitente obligatorio")
    public String remitente;

    @Pattern(regexp = "^[0-9]{10}$", message = "El número debe tener 10 dígitos")
    public String numeroTelefono;

    @NotBlank(message = "Mensaje obligatorio")
    public String mensaje;
}
