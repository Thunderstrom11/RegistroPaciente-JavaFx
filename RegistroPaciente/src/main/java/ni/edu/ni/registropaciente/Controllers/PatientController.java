package ni.edu.ni.registropaciente.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import ni.edu.ni.registropaciente.Methods.PatientValidator;
import ni.edu.ni.registropaciente.Models.Patient;
import ni.edu.ni.registropaciente.dao.PatientDAO;

import java.time.LocalDate;

public class PatientController {

    private final PatientDAO patients = new PatientDAO();

    @FXML
    private TextField txtNames;
    @FXML
    private TextField txtSurnames;
    @FXML
    private DatePicker dpBirthDate;
    @FXML
    private CheckBox chbItsIntern;
    @FXML
    private RadioButton rdbtnMale;
    @FXML
    private RadioButton rdbtnFemale;
    @FXML
    private ToggleGroup gender;
    @FXML
    private Label lblCount;
    @FXML
    private Label lblMessage;
    @FXML
    private VBox boxPopUp;
    @FXML
    private TableView<Patient> tblPatients;
    @FXML
    private TableColumn<Patient, String> colName;
    @FXML
    private TableColumn<Patient, String> colSurname;
    @FXML
    private TableColumn<Patient, LocalDate> colBirthDate;
    @FXML
    private TableColumn<Patient, String> colGender;
    @FXML
    private TableColumn<Patient, Boolean> colIntern;
    @FXML
    public void initialize() {
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colSurname.setCellValueFactory(new PropertyValueFactory<>("surname"));
        colBirthDate.setCellValueFactory(new PropertyValueFactory<>("birthDate"));
        colGender.setCellValueFactory(new PropertyValueFactory<>("gender"));
        colIntern.setCellValueFactory(new PropertyValueFactory<>("intern"));
    }



    @FXML
    protected void agregarOnClick() {
        try{
            leerDatos();
            contarRegistros();
            limpiarCampos();
            llenarLista();
        }catch(IllegalArgumentException e) {
            mostrarAlerta(e.getMessage());
        } catch (Exception e) {
            mostrarAlerta("No se pudo agregar el paciente.");
        }

    }

    private void leerDatos() {
        String name = txtNames.getText();
        String surname = txtSurnames.getText();
        LocalDate birthDate = dpBirthDate.getValue();
        String gender = leerGenero();
        Boolean intern = chbItsIntern.isSelected();


        PatientValidator.validar(name, surname,birthDate, gender);
        agregarDatos(new Patient(name.trim(), surname.trim(), birthDate, intern, gender));
    }

    private void agregarDatos(Patient patient) {
        patients.agregar(patient);

    }

    private void contarRegistros() {
        lblCount.setText("Registros almacenados" + patients.obtenerRegistro().size());
    }

    private void limpiarCampos() {
        txtNames.clear();
        txtSurnames.clear();
        dpBirthDate.setValue(null);
        chbItsIntern.setSelected(false);
        txtNames.requestFocus();
        gender.selectToggle(null);
        lblMessage.setText("");
    }

    private String leerGenero() {
        if (gender.getSelectedToggle() == null) {
            return null;
        }
        if (rdbtnMale.isSelected()) {
            return "Masculino";
        }
        return "Femenino";
    }

    @FXML
    protected void onShowPopupClick() {
        llenarLista();
        boxPopUp.setVisible(true);
        boxPopUp.setManaged(true);
    }

    @FXML
    protected void onClosePopupClick() {
        boxPopUp.setVisible(false);
        boxPopUp.setManaged(false);
    }

    private void llenarLista() {
        tblPatients.getItems().clear();
        tblPatients.getItems().addAll(patients.obtenerRegistro());
    }


    private void mostrarAlerta(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Error:");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}



