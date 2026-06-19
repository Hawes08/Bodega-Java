package Lógica;

public class Ventas {
    int id_vent;
    java.time.LocalDateTime fHora_vent;
    double bruto_vent;
    double igv_vent; 
    double neto_vent;

    public Ventas(int id_vent, java.time.LocalDateTime fHora_vent, double bruto_vent, double igv_vent, double neto_vent) {
        this.id_vent = id_vent;
        this.fHora_vent = fHora_vent;
        this.bruto_vent = bruto_vent;
        this.igv_vent = igv_vent;
        this.neto_vent = neto_vent;
    }
    
    /*GETS*/
    public int getId_vent() {return id_vent;}
    public java.time.LocalDateTime getfHora_vent() {return fHora_vent;}
    public double getBruto_vent() {return bruto_vent;}
    public double getIgv_vent() {return igv_vent;}
    public double getNeto_vent() {return neto_vent;}
    
    /*SETS*/
    public void setId_vent(int id_vent) {this.id_vent = id_vent;}
    public void setfHora_vent(java.time.LocalDateTime fHora_vent) {this.fHora_vent = fHora_vent;}
    public void setBruto_vent(double bruto_vent) {this.bruto_vent = bruto_vent;}
    public void setIgv_vent(double igv_vent) {this.igv_vent = igv_vent;}
    public void setNeto_vent(double neto_vent) {this.neto_vent = neto_vent;}

    

    

    

    

    

    
    
    
    
}
