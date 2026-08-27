package ni.edu.ni.registropaciente.Interfaces;

import java.util.List;

public interface Crud <T>{

    public void agregar(T entidad);
    public List<T> obtenerRegistro();

}
