public class Produit {
    private String nom;
    private float prix;
    private Fabricant fabricant;

    public Produit(String nom, float prix, Fabricant fabricant) {
        this.nom = nom;
        this.prix = prix;
        this.fabricant = fabricant;
    }

    public String getNom() {
        return nom;
    }

    public float getPrix() {
        return prix;
    }

    public Fabricant getFabricant() {
        return fabricant;
    }

    public String toString() {
        return nom + " " + prix + " " + fabricant.toString();
    }
}