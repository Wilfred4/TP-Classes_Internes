import java.util.*;

public class GestionnaireStock {
    private List<Produit> stock = new ArrayList<>();

    public void ajouterProduit(Produit p) {
        stock.add(p);
    }

    public List<Produit> filtrerEtTrier(String categorie, double prixMax, int quantiteMin) {
        interface Filtre {
            boolean accepter(Produit p);
        }

        class FiltreCompose implements Filtre {
            public boolean accepter(Produit p) {
                return p.getCategorie().equals(categorie)
                        && p.getPrix() <= prixMax
                        && p.getQuantite() >= quantiteMin;
            }
        }

        Filtre filtre = new FiltreCompose();
        List<Produit> resultat = new ArrayList<>();

        for (Produit p : stock) {
            if (filtre.accepter(p)) {
                resultat.add(p);
            }
        }

        resultat.sort((a, b) -> Double.compare(a.getPrix(), b.getPrix()));

        return resultat;
    }

    public static void main(String[] args) {
        GestionnaireStock gs = new GestionnaireStock();

        gs.ajouterProduit(new Produit("Laptop Pro", "Informatique", 1200.0, 5));
        gs.ajouterProduit(new Produit("Souris", "Informatique", 25.0, 30));
        gs.ajouterProduit(new Produit("Clavier", "Informatique", 75.0, 15));
        gs.ajouterProduit(new Produit("Ecran 4K", "Informatique", 450.0, 8));
        gs.ajouterProduit(new Produit("Chaise Gamer", "Mobilier", 350.0, 3));
        gs.ajouterProduit(new Produit("Bureau", "Mobilier", 200.0, 10));
        gs.ajouterProduit(new Produit("Webcam", "Informatique", 90.0, 2));
        gs.ajouterProduit(new Produit("Casque Audio", "Informatique", 120.0, 12));

        System.out.println("Informatique <= 200€, quantité >= 5");
        List<Produit> r1 = gs.filtrerEtTrier("Informatique", 200.0, 5);
        r1.forEach(System.out::println);

        System.out.println("\nMobilier <= 400€, quantité >= 3");
        List<Produit> r2 = gs.filtrerEtTrier("Mobilier", 400.0, 3);
        r2.forEach(System.out::println);
    }
}