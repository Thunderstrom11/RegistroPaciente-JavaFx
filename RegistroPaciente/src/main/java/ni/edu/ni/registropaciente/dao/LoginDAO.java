package ni.edu.ni.registropaciente.dao;

import ni.edu.ni.registropaciente.Models.User;

import java.util.ArrayList;
import java.util.List;

public class LoginDAO {

    private final List<User> users = new ArrayList<>();

    public LoginDAO() {

        users.add(new User("admin", "1234"));
    }

    public boolean login(String username, String password) {
        String user = validarEntrada(username, "el usuario");
        String pass = validarEntrada(password, "la contraseña");
        User seleccionado = buscar(user);
        if (seleccionado == null) {
            return false;
        }
        return seleccionado.validarPassword(pass);
    }

    public User buscar(String username) {
        String user = validarEntrada(username, "el usuario");
        for (User usuario : users) {
            if (usuario.getUsername().equalsIgnoreCase(user)) {
                return usuario;
            }
        }
        return null;
    }


    private String validarEntrada(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingresa " + campo + ".");
        }
        return valor.trim();
    }

}
