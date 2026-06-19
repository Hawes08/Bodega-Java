package Lógica;

public class Comprobantes {
    int id_comp;
    String num_comp;
    java.time.LocalDateTime fEmi_comp;
    Ventas venta;

    public Comprobantes(int id_comp, String num_comp, java.time.LocalDateTime fEmi_comp, Ventas venta) {
        this.id_comp = id_comp;
        this.num_comp = num_comp;
        this.fEmi_comp = fEmi_comp;
        this.venta = venta;
    }
    
    /*GETS*/
    public int getId_comp() {return id_comp;}
    public String getNum_comp() {return num_comp;}
    public java.time.LocalDateTime getfEmi_comp() {return fEmi_comp;}
    public Ventas getVenta() {return venta;}
    
    /*SETS*/
    public void setId_comp(int id_comp) {this.id_comp = id_comp;}
    public void setNum_comp(String num_comp) {this.num_comp = num_comp;}
    public void setfEmi_comp(java.time.LocalDateTime fEmi_comp) {this.fEmi_comp = fEmi_comp;}
    public void setVenta(Ventas venta) {this.venta = venta;}
    
    
}
