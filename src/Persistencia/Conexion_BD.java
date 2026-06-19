package Persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion_BD {
    private static Conexion_BD instancia;
    private Connection conexion;

    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=Bodega;integratedSecurity=true;encrypt=false;trustServerCertificate=true;";
    private static final String USER = ""; 
    private static final String PASSWORD = "";

    private Conexion_BD() {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            this.conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("¡Conexión exitosa a SQL Server!");
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException("Error crítico al conectar con la BD: " + e.getMessage());
        }
    }

    public static synchronized Conexion_BD getInstancia() {
        try {
            if (instancia == null || instancia.getConexion() == null || instancia.getConexion().isClosed()) {
                instancia = new Conexion_BD();
            }
        } catch (SQLException e) {
            instancia = new Conexion_BD();
        }
        return instancia;
    }

    public Connection getConexion() {
        return conexion;
    }
}