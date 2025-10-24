import java.util.HashMap;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class Catalogue 
{
    HashMap <String,Produit> produits;
    public Catalogue () 
    {
        produits=new HashMap<>();
    }
    public void addProduit (String nom,float prix,String nomFabricant , String paysFabricant) throws IllegalArgumentException
    {
        if ( produits.containsKey(nom))
        {
            throw new IllegalArgumentException();
        }
        Fabricant fabricant= new Fabricant(nomFabricant, paysFabricant);
        Produit produit = new Produit(nom, prix, fabricant);
        produits.put(nom, produit);
    }
    public String toString ()
    {
        StringBuilder infoProduits=new StringBuilder();
        Iterator<String> iteratorKey=produits.keySet().iterator();
        Iterator<Produit> iteratorValue=produits.values().iterator();
        while (iteratorKey.hasNext())
        {
            String info=" la cle est "+iteratorKey.next()+" et ces info sont "+iteratorValue.next().toString()+ "\n";
            infoProduits.append(info);
        }
        return " le Cattalogue est compose de : \n"+infoProduits;
    }
    public float totalPrixFabricant(String nomFabricant) throws NoSuchElementException
    {
        Iterator<Produit> iterator=produits.values().iterator();
        Boolean existe=false;
        while (iterator.hasNext()  && !existe)
        {
            if (iterator.next().getFabricant().getNom().equals(nomFabricant))
            {
                existe=true;
            }
        }
        if (!existe )
        {
            throw new NoSuchElementException();
        }
        else
        {
            iterator=produits.values().iterator();
            float totalPrix=0;
            Produit produit;
            Fabricant fabricant;
            while (iterator.hasNext())
            {
                produit=iterator.next();
                fabricant=produit.getFabricant();
                if (fabricant.getNom().equals(nomFabricant))
                {
                    totalPrix+=produit.getPrix();
                }
            }
            return totalPrix;
        }
    }
}
