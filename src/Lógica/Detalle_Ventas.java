package Lógica;

public class Detalle_Ventas {
    int id_dVent;
    int cant_dVent;
    double pUni_dVent;
    double sTotal_dVent;
    Ventas venta;
    Productos producto;
    

    public Detalle_Ventas(int id_dVent, int cant_dVent, double pUni_dVent, double sTotal_dVent, Ventas venta, Productos producto) {
        this.id_dVent = id_dVent;
        this.cant_dVent = cant_dVent;
        this.pUni_dVent = pUni_dVent;
        this.sTotal_dVent = sTotal_dVent;
        this.venta = venta;
        this.producto = producto;
 
    }
    
    /*GETS*/
    public int getId_dVent() {return id_dVent;}
    public int getCant_dVent() {return cant_dVent;}
    public double getpUni_dVent() {return pUni_dVent;}
    public double getsTotal_dVent() {return sTotal_dVent;}
    public Ventas getVenta() {return venta;}
    public Productos getproducto() {return producto;}
    
    /*SETS*/
    public void setId_dVent(int id_dVent) {this.id_dVent = id_dVent;}
    public void setCant_dVent(int cant_dVent) {this.cant_dVent = cant_dVent;}
    public void setpUni_dVent(double pUni_dVent) {this.pUni_dVent = pUni_dVent;}
    public void setsTotal_dVent(double sTotal_dVent) {this.sTotal_dVent = sTotal_dVent;}
    public void setVenta(Ventas venta) {this.venta = venta;}
    public void setProducto(Productos producto) {this.producto = producto;}
    
}
