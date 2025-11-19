package ec.edu.uta.autor.connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    private static final String BASE_URL = "jdbc:mysql://localhost:3306/soa";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection obtenerConexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(BASE_URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
