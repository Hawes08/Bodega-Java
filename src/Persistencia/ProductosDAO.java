package Persistencia;

import Lógica.Productos;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ProductosDAO {
    
    private Connection con = Conexion_BD.getInstancia().getConexion();

    public void guardar(Productos p) {
        String sql = "INSERT INTO PRODUCTOS (id_prod, nom_prod, desc_prod, precio_prod, sAct_prod, id_cate) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getId_prod());
            ps.setString(2, p.getNom_prod());
            ps.setString(3, p.getDesc_prod());
            ps.setDouble(4, p.getPrecio_prod());
            ps.setInt(5, p.getsAct_prod());
            
            ps.setInt(6, p.getCategoria().getId_cate());
            
            ps.executeUpdate();
            System.out.println("¡Producto '" + p.getNom_prod() + "' guardado con éxito!");
            
        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar el producto: " + e.getMessage());
        }
    }
    
    public java.util.List<Lógica.Productos> listar() {
    java.util.List<Lógica.Productos> lista = new java.util.ArrayList<>();
    String sql = "SELECT p.id_prod, p.nom_prod, p.desc_prod, p.precio_prod, p.sAct_prod, c.id_cate, c.nom_cate " +
                 "FROM PRODUCTOS p INNER JOIN CATEGORIAS c ON p.id_cate = c.id_cate";
                 
    try (java.sql.Connection con = Persistencia.Conexion_BD.getInstancia().getConexion();
         java.sql.PreparedStatement ps = con.prepareStatement(sql);
         java.sql.ResultSet rs = ps.executeQuery()) {
         
        while (rs.next()) {
            Lógica.Categorias c = new Lógica.Categorias(rs.getInt("id_cate"), rs.getString("nom_cate"), "");
            
            Lógica.Productos p = new Lógica.Productos(
                rs.getInt("id_prod"),
                rs.getString("nom_prod"),
                rs.getString("desc_prod"),
                rs.getDouble("precio_prod"),
                rs.getInt("sAct_prod"),
                c
            );
            lista.add(p);
        }
    } catch (java.sql.SQLException e) {
        System.err.println("Error al listar productos: " + e.getMessage());
    }
    return lista;
    }

    public void modificar(Lógica.Productos p) throws java.sql.SQLException {
        String sql = "UPDATE PRODUCTOS SET nom_prod = ?, desc_prod = ?, precio_prod = ?, sAct_prod = ?, id_cate = ? WHERE id_prod = ?";

        try (java.sql.Connection con = Persistencia.Conexion_BD.getInstancia().getConexion();
             java.sql.PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNom_prod());
            ps.setString(2, p.getDesc_prod());
            ps.setDouble(3, p.getPrecio_prod());
            ps.setInt(4, p.getsAct_prod());
            ps.setInt(5, p.getCategoria().getId_cate());
            ps.setInt(6, p.getId_prod()); 

            ps.executeUpdate();
        }
    }

    public void eliminar(int idProd) throws java.sql.SQLException {
        String sql = "DELETE FROM PRODUCTOS WHERE id_prod = ?";

        try (java.sql.Connection con = Persistencia.Conexion_BD.getInstancia().getConexion();
             java.sql.PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idProd);
            ps.executeUpdate();
        }
    }
    
    public Lógica.Productos buscarPorId(int id) {
    String sql = "SELECT p.id_prod, p.nom_prod, p.precio_prod, p.sAct_prod FROM PRODUCTOS p WHERE p.id_prod = ?";
    try (java.sql.Connection con = Persistencia.Conexion_BD.getInstancia().getConexion();
         java.sql.PreparedStatement ps = con.prepareStatement(sql)) {
         
        ps.setInt(1, id);
        try (java.sql.ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                // Creamos un objeto temporal solo con los datos necesarios para la venta
                return new Lógica.Productos(
                    rs.getInt("id_prod"),
                    rs.getString("nom_prod"),
                    "", // descripción vacía temporal
                    rs.getDouble("precio_prod"),
                    rs.getInt("sAct_prod"),
                    null // categoría nula temporal
                );
            }
        }
    } catch (java.sql.SQLException e) {
        System.err.println("Error al buscar producto: " + e.getMessage());
    }
    return null; // Devuelve null si no lo encuentra
}
}
