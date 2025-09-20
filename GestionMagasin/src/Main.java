import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        //produit vide
        //Produit produitVide = new Produit();


        Produit lait = new Produit(1021, "Lait", "Delice", 0.0);
        Produit yaourt = new Produit(2510, "Yaourt", "Vitalait", 0.0);
        Produit tomate = new Produit(3250, "Tomate", "Sicam", 1.200);

        lait.afficher();
        yaourt.afficher();
        tomate.afficher();

        //prix modifie
        lait.setPrix(0.700);
        lait.afficher();

        //informations manquantes pour yaourt
        yaourt.setPrix(0.500);


        lait.afficher();
        yaourt.afficher();

        System.out.println(lait.toString());
        System.out.println(yaourt.toString());
        System.out.println(tomate.toString());


        lait.setDateExp(LocalDate.of(2025, 12, 31));
        yaourt.setDateExp(LocalDate.of(2025, 10, 15));
        tomate.setDateExp(LocalDate.of(2025, 9, 30));

        lait.afficher();
        yaourt.afficher();
        tomate.afficher();
    }
}