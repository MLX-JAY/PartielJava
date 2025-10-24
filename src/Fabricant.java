public class Fabricant {
    private String nom;
    private String pays;

    public Fabricant(String nom, String pays) {
        this.nom = nom;
        this.pays = pays;
    }

    public String getNom() {
        return nom;
    }

    public String getPays() {
        return pays;
    }

    public String toString() {
        return nom + " " + pays;
    }
}