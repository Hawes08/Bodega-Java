package Persistencia;

import Lógica.Categorias;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CategoriasDAO {
    
    private Connection con = Conexion_BD.getInstancia().getConexion();

    public void guardar(Categorias c) {

        String sql = "INSERT INTO CATEGORIAS (id_cate, nom_cate, desc_cate) VALUES (?, ?, ?)";
        
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, c.getId_cate());
            ps.setString(2, c.getNom_cate());
            ps.setString(3, c.getDesc_cate());
            
            ps.executeUpdate();
            System.out.println("¡Categoría guardada con éxito en SQL Server!");
            
        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar la categoría: " + e.getMessage());
        }
    }
}
