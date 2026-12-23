/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Funciones;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

/**
 *
 * @author Silve
 */
public class FireBase {
    
    // Consola de Firebase > Configuración del proyecto > Clave de API web
    private static final String API_KEY = "AIzaSyCRfIu5151y106J0fLNevfmwmvuDvk7f7E";
    private static final String BASE = "https://identitytoolkit.googleapis.com/v1/accounts:";

    private final HttpClient http = HttpClient.newHttpClient();
    
    /** uid identifica al usuario; idToken autoriza las peticiones (durante 1 hora). */
    public record Sesion(String uid, String email, String idToken, String refreshToken) {}

    public CompletableFuture<Sesion> iniciarSesion(String email, String clave) {
        return enviar("signInWithPassword", email, clave);
    }

    public CompletableFuture<Sesion> registrar(String email, String clave) {
        return enviar("signUp", email, clave);
    }

    private CompletableFuture<Sesion> enviar(String accion, String email, String clave) {
        JsonObject cuerpo = new JsonObject();
        cuerpo.addProperty("email", email);
        cuerpo.addProperty("password", clave);
        cuerpo.addProperty("returnSecureToken", true);

        HttpRequest peticion = HttpRequest.newBuilder(URI.create(BASE + accion + "?key=" + API_KEY))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(cuerpo.toString()))
                .build();

        return http.sendAsync(peticion, HttpResponse.BodyHandlers.ofString()).thenApply(r -> {
            JsonObject json = JsonParser.parseString(r.body()).getAsJsonObject();
            if (r.statusCode() != 200) {
                String codigo = json.getAsJsonObject("error").get("message").getAsString();
                throw new RuntimeException(traducir(codigo));
            }
            return new Sesion(
                    json.get("localId").getAsString(),
                    json.get("email").getAsString(),
                    json.get("idToken").getAsString(),
                    json.get("refreshToken").getAsString());
        });
    }

    private static String traducir(String codigo) {
        if (codigo.startsWith("WEAK_PASSWORD")) return "La contraseña debe tener al menos 6 caracteres.";
        return switch (codigo) {
            case "EMAIL_EXISTS" -> "Ese correo ya está registrado.";
            case "INVALID_LOGIN_CREDENTIALS", "EMAIL_NOT_FOUND", "INVALID_PASSWORD" ->
                    "Correo o contraseña incorrectos.";
            case "INVALID_EMAIL" -> "El correo no es válido.";
            default -> "No se pudo completar la operación (" + codigo + ").";
        };
    }
}
