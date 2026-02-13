package org.lab1;


import java.util.HashSet;
import java.util.Set;

import org.lab1.dto.eliminarCorreo;
import org.lab1.dto.enviarCorreo;
import org.lab1.dto.iniciarSesion;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import jakarta.validation.Valid;

@Path("/api")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class apiSource {
     private static final String PASSWORD_ESTATICA = "123456";

    // Simulación de correos existentes
private static final Set<Long> correos = new HashSet<>();

static {
    correos.add(1L);
    correos.add(2L);
    correos.add(3L);
    correos.add(4L);
}
 // =========================
    // POST /inicioSesion
    // =========================
    @POST
    @Path("/inicioSesion")
    public Response inicioSesion(@Valid iniciarSesion request) {

        if (!request.password.equals(PASSWORD_ESTATICA)) {
            return Response.status(Response.Status.UNAUTHORIZED)
                    .entity("{\"error\":\"Contraseña incorrecta\"}")
                    .build();
        }

        return Response.ok("{\"mensaje\":\"Inicio de sesión exitoso\"}")
                .build();
    }

    // =========================
    // POST /enviarCorreo
    // =========================
    @POST
    @Path("/enviarCorreo")
    public Response enviarCorreo(@Valid enviarCorreo request) {

        return Response.ok("{\"mensaje\":\"Correo enviado correctamente a "
                + request.remitente +
                " con número " + request.numeroTelefono + "\"}")
                .build();
    }


    // =========================
    // DELETE /eliminar/{id}
    // =========================
 @DELETE
@Path("/eliminar/{id}")
public Response eliminarCorreo(@PathParam("id") Long id,
                               @Valid eliminarCorreo request) {

    if (!correos.contains(id)) {
        return Response.status(Response.Status.NOT_FOUND)
                .entity("{\"error\":\"Correo no encontrado\"}")
                .build();
    }

    correos.remove(id);

    return Response.ok("{\"mensaje\":\"Correo ID " + id +
            " eliminado. Motivo: " + request.motivo + "\"}")
            .build();
}
}
