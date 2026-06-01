public class Main {
    public static void main(String[] args) {
        Produit p1=new Produit("1","produit1",200);

        System.out.println(p1.getNom());
        p1.afficher();
//        Produit.setNbProduit(2);
        System.out.println(Produit.getNbProduit());


        Produit p2=new Produit("2","produit2",300);
        p2.setNom("produit2");
        System.out.println(p2.getNom());
        p2.afficher();
        System.out.println("le nombre de produits : "+Produit.getNbProduit());

        System.out.println("-----------------------------------");

        ProduitElectric PE =new ProduitElectric("3","produit3",500,10);
        PE.afficher();

       //hetha polymorphisme : Commande c1= new CommandeExpress
        Commande c1= new CommandeExpress("1",10) ;// abstrate on ne peut lui faire objet
        System.out.println(c1.calculerTotal());
        c1.afficher();

        Commande c2=new CommandeNormale("2",20);
        System.out.println(c2.calculerTotal());

        //interface
       CommandeExpress c3=new CommandeExpress("5",40);
       c3.payer(100);

}
}
//static : tnajem taaytelha b esem l classe => partageable entre toutes les classes