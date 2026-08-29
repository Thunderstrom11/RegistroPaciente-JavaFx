package ni.edu.ni.registropaciente.Methods;

import java.time.LocalDate;

public class PatientValidator {

    public static void validar(String name, String surname, LocalDate birthDate, String gender) {
        validarTexto(name, " nombres ");
        validarTexto(surname, " apellidos ");
        validarFecha(birthDate);
        validarSexo(gender);
    }

    private static void validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(" Campo " + campo + "vacio ");
        }
    }

    private static void validarFecha(LocalDate birthDate) {
        if (birthDate == null) {
            throw new IllegalArgumentException(" Fecha de nacimiento vacia ");
        }
        if (birthDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(" La fecha de nacimiento no puede ser futura ");
        }
    }

    private static void validarSexo(String gender) {
        if (gender == null || gender.trim().isEmpty()) {
            throw new IllegalArgumentException(" Seleccione el sexo ");
        }
    }
}
