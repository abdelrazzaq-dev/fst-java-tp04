package ma.project.test;

import ma.project.bean.Article;
import ma.project.bean.Categorie;

public class TestApp {
    public static void main(String[] args) {
        Categorie opr = new Categorie("Ordinateur Portable", "(O PR)");
        Categorie opo = new Categorie("Ordinateur Post", "(O PO)");
        Categorie[] categories = { opr, opo };

        Article a1 = new Article(14, "Lenovo ThinkPad", opr);
        Article a2 = new Article(13, "Lenovo Yoga", opr);
        Article a3 = new Article(12, "Lenovo Station", opo);
        Article a4 = new Article(11, "Lenovo Space", opo);
        Article[] articles = { a1, a2, a3, a4 };

        for (Categorie categorie : categories) {
            System.out.println(categorie.getLibelle() + " :");
            for (Article article : articles) {
                if (article.getCategorie().getId() == categorie.getId()) {
                    System.out.println("    - " + article.toString());
                }
            }
        }
    }
}
