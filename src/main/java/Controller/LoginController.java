/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;

/**
 *
 * @author Silve
 */
public class LoginController {
    @FXML
    private Button btn_Cerrar;
    
    @FXML
    private void cerrarVentana() {
        Stage stage = (Stage) btn_Cerrar.getScene().getWindow();
        stage.close();
    }
}
