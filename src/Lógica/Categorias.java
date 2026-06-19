package Lógica;

public class Categorias {
    int id_cate;
    String nom_cate;
    String desc_cate;

    public Categorias(int id_cate, String nom_cate, String desc_cate) {
        this.id_cate = id_cate;
        this.nom_cate = nom_cate;
        this.desc_cate = desc_cate;
    }
    
    /*GETS*/
    public int getId_cate() {return id_cate;}
    public String getNom_cate() {return nom_cate;}
    public String getDesc_cate() {return desc_cate;}
    
    /*SETS*/
    public void setId_cate(int id_cate) {this.id_cate = id_cate;}
    public void setNom_cate(String nom_cate) {this.nom_cate = nom_cate;}
    public void setDesc_cate(String desc_cate) {this.desc_cate = desc_cate;}
    
    
    
}
