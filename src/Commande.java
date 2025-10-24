import java.util.ArrayList;
import java.util.Iterator;

public class Commande 
{
    private String id;
    private ArrayList<Produit> produits;
    public Commande (String id)
    {
        this.id=id;
        produits= new ArrayList<>();
    }
    public void addProduit (String nom,float prix,String nomFabricant , String paysFabricant)    
    {
        Fabricant fabricant= new Fabricant(nomFabricant, paysFabricant);
        Produit produit = new Produit(nomFabricant, prix, fabricant);
        produits.add(produit);
    }
    public String toString ()
    {
        StringBuilder infoProduits=new StringBuilder();
        Iterator<Produit> iterator=produits.iterator();
        while (iterator.hasNext())
        {
            String info=iterator.next().toString();
            infoProduits.append(info+"\n");
        }
        return "le num de la commande est "+id+ " et ces produits sont : \n"+infoProduits;
    }
}
