package config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String URL = "jdbc:mysql://localhost:3306/crud_jdbc";
    private static final String ROOT = "3306";
    private static final String PASSWORD = "";

    public static Connection getConnection()  {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL, ROOT, PASSWORD);
            System.out.println("Conexion a la base de datos exitosa");
        } catch (Exception e) {
            System.out.println("Error al conectar con la base de datos");
        }
        return conn;
    }
}