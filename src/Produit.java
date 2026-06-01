public class Produit {
    private String reference;
    private String nom;
    private double prix;
    private static int nbProduit;

    public Produit(String reference, String nom, double prix){
        this.reference=reference;
        this.nom=nom;
        this.prix=prix;
        nbProduit++;
    }
    public String getReference(){
        return reference;
    }

    public void setReference(String reference){
        this.reference=reference;
    }

    public String getNom(){
        return  nom;
    }

    public void setNom(String nom){
        this.nom=nom;
    }

    public double getPrix(){
        return  prix;
    }

    public void setPrix(double prix){
        this.prix=prix;
    }

    public static int getNbProduit(){
        return  nbProduit;
    }

    public static void setNbProduit(int nbProduit){
        Produit.nbProduit=nbProduit;
    }

    public void afficher(){
        System.out.println("reference : "+reference+ " | nom : "+ nom+ " | prix :"+prix+" | nombre produits : "+nbProduit);
    }
}
// role de constructeur => initialisation d'objet