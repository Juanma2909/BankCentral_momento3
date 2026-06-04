package bankcentral.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {

    private static final String URL      = "jdbc:mysql://localhost:3306/bankcentral"
            + "?useSSL=false&serverTimezone=America/Bogota"
            + "&allowPublicKeyRetrieval=true";
    private static final String USUARIO  = "bankuser";
    private static final String CLAVE    = "bankpass123";

    private static ConexionDB instancia;
    private Connection conexion;

    private ConexionDB() throws SQLException {
        this.conexion = DriverManager.getConnection(URL, USUARIO, CLAVE);
        System.out.println("✅ Conexión a MySQL establecida correctamente.");
    }

    public static ConexionDB getInstancia() throws SQLException {
        if (instancia == null || instancia.conexion.isClosed()) {
            instancia = new ConexionDB();
        }
        return instancia;
    }

    public Connection getConexion() {
        return conexion;
    }

    public static void cerrar() {
        try {
            if (instancia != null && !instancia.conexion.isClosed()) {
                instancia.conexion.close();
                System.out.println("🔒 Conexión a MySQL cerrada.");
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar la conexión: " + e.getMessage());
        }
    }
}