public class App 
{
    
    public static void main(String[] args) {
        Catalogue catalogue = new Catalogue();

        try {
            // Ajout de quelques produits
            catalogue.addProduit("Laptop", 1000, "Lenovo", "France");
            catalogue.addProduit("Smartphone", 800, "Samsung", "Corée du Sud");
            catalogue.addProduit("Casque", 150, "Sony", "Japon");
            catalogue.addProduit("Écran", 300, "Lenovo", "France");
            catalogue.addProduit("Clavier", 60, "Logitech", "Suisse");

            // Afficher tout le catalogue
            System.out.println(catalogue);

            // Calculer le prix total pour un fabricant
            String nomFabricant = "Lenovo";
            float total = catalogue.totalPrixFabricant(nomFabricant);
            System.out.println("Prix total des produits fabriqués par " + nomFabricant + " = " + total);

            // Test d’un fabricant inexistant
            try {
                catalogue.totalPrixFabricant("Apple");
            } catch (Exception e) {
                System.out.println("Fabricant Apple non trouvé !");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : le produit existe déjà !");
        }
    
}
}



