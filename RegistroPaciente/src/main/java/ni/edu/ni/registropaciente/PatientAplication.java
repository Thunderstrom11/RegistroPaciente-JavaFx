package ni.edu.ni.registropaciente;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class PatientAplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(
                PatientAplication.class.getResource("login.fxml")
        );
        Scene scene = new Scene(fxmlLoader.load(), 450, 400);
        stage.setTitle("Registro de Pacientes");
        stage.setScene(scene);
        stage.show();
    }
}
