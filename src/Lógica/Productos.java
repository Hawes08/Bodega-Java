package Lógica;

public class Productos {
    int id_prod;
    String nom_prod;
    String desc_prod;
    double precio_prod;
    int sAct_prod;
    Categorias categoria;

    public Productos(int id_prod, String nom_prod, String desc_prod, double precio_prod, int sAct_prod, Categorias categoria) {
        this.id_prod = id_prod;
        this.nom_prod = nom_prod;
        this.desc_prod = desc_prod;
        this.precio_prod = precio_prod;
        this.sAct_prod = sAct_prod;
        this.categoria = categoria;
    }
    
    /*GETS*/
    public int getId_prod() {return id_prod;}
    public String getNom_prod() {return nom_prod;}
    public String getDesc_prod() {return desc_prod;}
    public double getPrecio_prod() {return precio_prod;}
    public int getsAct_prod() {return sAct_prod;}
    public Categorias getCategoria() { return categoria;}
    
    /*SETS*/
    public void setId_prod(int id_prod) {this.id_prod = id_prod;}
    public void setNom_prod(String nom_prod) {this.nom_prod = nom_prod;}
    public void setDesc_prod(String desc_prod) {this.desc_prod = desc_prod;}
    public void setPrecio_prod(double precio_prod) {this.precio_prod = precio_prod;}
    public void setsAct_prod(int sAct_prod) {this.sAct_prod = sAct_prod;}
    public void setCategoria(Categorias categoria) {this.categoria = categoria;}
    
}
