/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import Funciones.FireBase;
import Funciones.FireBase.Sesion;
import com.mycompany.javafxeje.App;
import java.util.concurrent.CompletableFuture;
import javafx.application.Platform;

/**
 *
 * @author Silve
 */
public class LoginController {
    @FXML private Button btn_Cerrar;
    @FXML private Button btn_entrar;
    @FXML private Button btn_registrar;
    @FXML private Button btn_google;
    @FXML private TextField text_usuario;
    @FXML private PasswordField text_contra;
    
    @FXML private Label mensaje;
    
     private final FireBase auth = new FireBase();
     public static Sesion sesionActual;
     
     @FXML
    private void entrar() {
        if (validar()) procesar(auth.iniciarSesion(email(), text_contra.getText()));
    }

    @FXML
    private void registrar() {
        if (validar()) procesar(auth.registrar(email(), text_contra.getText()));
    }

    private String email() {
        return text_usuario.getText().trim();
    }

    private boolean validar() {
        if (email().isEmpty() || text_contra.getText().isEmpty()) {
            mensaje.setText("Escribe tu correo y contraseña.");
            return false;
        }
        return true;
    }

    private void procesar(CompletableFuture<Sesion> tarea) {
        bloquear(true);
        mensaje.setText("");
        // La respuesta llega en otro hilo: se regresa al hilo de JavaFX
        tarea.whenComplete((sesion, error) -> Platform.runLater(() -> {
            bloquear(false);
            if (error != null) {
                Throwable causa = error.getCause() != null ? error.getCause() : error;
                mensaje.setText(causa instanceof IOException
                        ? "No hay conexión con el servidor." : causa.getMessage());
                return;
            }
            sesionActual = sesion;
            text_contra.clear();
            try {
                App.setRoot("primary");
            } catch (IOException e) {
                mensaje.setText("No se pudo abrir la siguiente pantalla.");
            }
        }));
    }

    private void bloquear(boolean valor) {
        btn_entrar.setDisable(valor);
        btn_registrar.setDisable(valor);
    }
    
    //Cerrar ventana
    @FXML
    private void cerrarVentana() {
        Stage stage = (Stage) btn_Cerrar.getScene().getWindow();
        stage.close();
    }
    
    
}
