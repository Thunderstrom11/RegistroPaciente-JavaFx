package ni.edu.ni.registropaciente.dao;

import ni.edu.ni.registropaciente.Interfaces.Crud;
import ni.edu.ni.registropaciente.Models.Patient;

import java.util.ArrayList;
import java.util.List;

public class PatientDAO implements Crud <Patient> {

    List<Patient> patients;


    public PatientDAO() {
        patients = new ArrayList<>();
    }


    @Override
    public void agregar(Patient entidad) {
        patients.add(entidad);

    }

    @Override
    public List<Patient> obtenerRegistro() {
        return patients;
    }



}
