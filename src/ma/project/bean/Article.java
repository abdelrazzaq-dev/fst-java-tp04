package ma.project.bean;

public class Article {
    private static int compteur = 0;
    private final int id;
    private String designation;
    private int code;
    private Categorie categorie;

    public Article(int code, String designation, Categorie categorie) {
        this.id = ++compteur;
        this.code = code;
        this.designation = designation;
        this.categorie = categorie;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public Categorie getCategorie() {
        return categorie;
    }

    public void setCategorie(Categorie categorie) {
        this.categorie = categorie;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return id + " " + code + " " + designation;
    }
}
