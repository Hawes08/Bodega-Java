package Persistencia;

import Lógica.Ventas;
import Lógica.Detalle_Ventas;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.sql.SQLException;
import java.util.List;

public class VentasDAO {
    
    private Connection con = Conexion_BD.getInstancia().getConexion();

    public void registrarVentaCompleta(Ventas v, List<Detalle_Ventas> detalles) {
        String sqlVenta = "INSERT INTO VENTAS (id_vent, fHora_vent, bruto_vent, igv_vent, neto_vent) VALUES (?, ?, ?, ?, ?)";
        String sqlDetalle = "INSERT INTO DETALLE_VENTAS (id_dVent, cant_dVent, pUni_dVent, sTotal_dVent, id_vent, id_prod) VALUES (?, ?, ?, ?, ?, ?)";
        
        try {

            con.setAutoCommit(false);
            
            try (PreparedStatement psVenta = con.prepareStatement(sqlVenta)) {
                psVenta.setInt(1, v.getId_vent());

                psVenta.setTimestamp(2, Timestamp.valueOf(v.getfHora_vent()));
                psVenta.setDouble(3, v.getBruto_vent());
                psVenta.setDouble(4, v.getIgv_vent());
                psVenta.setDouble(5, v.getNeto_vent());
                
                psVenta.executeUpdate();
            }
            
            try (PreparedStatement psDetalle = con.prepareStatement(sqlDetalle)) {
                for (Detalle_Ventas d : detalles) {
                    psDetalle.setInt(1, d.getId_dVent());
                    psDetalle.setInt(2, d.getCant_dVent());
                    psDetalle.setDouble(3, d.getpUni_dVent());
                    psDetalle.setDouble(4, d.getsTotal_dVent());
                    psDetalle.setInt(5, v.getId_vent()); 
                    psDetalle.setInt(6, d.getproducto().getId_prod()); 

                    psDetalle.executeUpdate();
                }
            }
            
            con.commit();
            System.out.println("¡Venta y detalles registrados en conjunto con éxito!");
            
        } catch (SQLException e) {
            try {
                con.rollback();
            } catch (SQLException ex) {
                System.err.println("Error al hacer rollback: " + ex.getMessage());
            }
            throw new RuntimeException("Error crítico en la transacción de venta: " + e.getMessage());
        } finally {
            try {
                con.setAutoCommit(true); 
            } catch (SQLException e) {
                System.err.println("Error al restaurar autoCommit: " + e.getMessage());
            }
        }
    }
}