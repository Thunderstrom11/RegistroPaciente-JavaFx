package ni.edu.ni.registropaciente.Controllers;

import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.util.Duration;
import ni.edu.ni.registropaciente.dao.LoginDAO;

import java.io.IOException;

public class LoginController {

    private final LoginDAO users = new LoginDAO();

    @FXML
    private TextField txtUsername;
    @FXML
    private TextField txtPassword;
    @FXML
    private Label lblMessage;
    @FXML
    private ImageView imgvLock;
    @FXML
    private Button btnLogin;

    private int intentos = 0;
    private static final int MAX_INTENTOS = 3;

    @FXML
    private void OnloginClick() {

        try {
            if (users.login(txtUsername.getText(), txtPassword.getText())) {
                intentos = 0;
                lblMessage.setText("Acceso permitido");
                imgvLock.setImage(new Image("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRtSlvOkh_W1HU30dns9P8p9RipKfYeV-CgU8GT43b9sg&s=10", true));
                btnLogin.setDisable(true);
                PauseTransition wait = new PauseTransition(Duration.seconds(3));
                wait.setOnFinished(e -> {
                    try {
                        openPatientApp();
                        closeLogin();
                    } catch (Exception ex) {
                        mostrarAlerta(ex.getMessage());
                        mostrarAlerta("No se pudo Iniciar Secion");
                    }
                });
                wait.play();
            } else {
                intentos++;
                if (intentos >= 3) {
                    mostrarAlerta("Se agotaron los 3 intentos.");
                    btnLogin.setDisable(true);
                    txtUsername.setDisable(true);
                    txtPassword.setDisable(true);
                } else {
                    mostrarAlerta("Usuario o contraseña incorrectos.");
                }
            }
        }catch(IllegalArgumentException e){
            mostrarAlerta(e.getMessage());
        }catch(Exception e){
            mostrarAlerta("No se pudo iniciar sesión.");
    }
}

    private void openPatientApp() throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/ni/edu/ni/registropaciente/patient.fxml")
        );
        Stage stage = new Stage();
        stage.setTitle("Registro de Pacientes");
        stage.setScene(new Scene(fxmlLoader.load()));
        stage.show();
    }
    private void closeLogin() {
        Stage actual = (Stage) txtUsername.getScene().getWindow();
        actual.close();
    }


    private void mostrarAlerta(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Error");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
