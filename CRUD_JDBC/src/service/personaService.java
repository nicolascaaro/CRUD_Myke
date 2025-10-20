package service;

import dao.PersonaDAO;
import model.Persona;
import java.util.List;

public class PersonaService {
    private final PersonaDAO dao = new PersonaDAO();

    public void agregarPersona(String nombre, int edad, String email) {
        dao.insertar(new Persona(0, nombre, edad, email));
    }

    public List<Persona> obtenerPersonas() {
        return dao.listar();
    }

    public void editarPersona(int id, String nombre, int edad, String email) {
        dao.actualizar(new Persona(id, nombre, edad, email));
    }

    public void borrarPersona(int id) {
        dao.eliminar(id);
    }
}
