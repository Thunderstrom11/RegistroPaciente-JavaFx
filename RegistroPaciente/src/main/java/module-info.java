module ni.edu.ni.registropaciente {
    requires javafx.controls;
    requires javafx.fxml;
    requires static lombok;

    opens ni.edu.ni.registropaciente.Controllers to javafx.fxml;
    exports ni.edu.ni.registropaciente.Models;
    exports ni.edu.ni.registropaciente;
    opens ni.edu.ni.registropaciente to javafx.fxml;
    exports ni.edu.ni.registropaciente.Controllers;
}
