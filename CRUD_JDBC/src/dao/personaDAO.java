package dao;

import config.Conexion;
import model.Persona;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PersonaDAO {

    public void insertar(Persona persona) {
        String sql = "INSERT INTO persona (nombre, edad, email) VALUES (?, ?, ?)";
        try (Connection conn = Conexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, persona.getNombre());
            ps.setInt(2, persona.getEdad());
            ps.setString(3, persona.getEmail());
            ps.executeUpdate();

            System.out.println("Persona insertada correctamente");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Persona> listar() {
        List<Persona> lista = new ArrayList<>();
        String sql = "SELECT * FROM persona";

        try (Connection conn = Conexion.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Persona persona = new Persona(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getInt("edad"),
                        rs.getString("email")
                );
                lista.add(persona);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public void actualizar(Persona persona) {
        String sql = "UPDATE persona SET nombre = ?, edad = ?, email = ? WHERE id = ?";

        try (Connection conn = Conexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, persona.getNombre());
            ps.setInt(2, persona.getEdad());
            ps.setString(3, persona.getEmail());
            ps.setInt(4, persona.getId());
            ps.executeUpdate();

            System.out.println("Persona actualizada correctamente");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM persona WHERE id = ?";

        try (Connection conn = Conexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Persona eliminada correctamente");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
