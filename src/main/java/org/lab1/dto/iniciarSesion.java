package org.lab1.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class iniciarSesion {
    @Email(message = "Debe ser un correo válido")
    @NotBlank(message = "Correo obligatorio")
    public String correo;

    @NotBlank(message = "Contraseña obligatoria")
    public String password;
}
