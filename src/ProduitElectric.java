import javax.swing.*;

public class ProduitElectric extends Produit{
    int DureeGarantie;
    public ProduitElectric(String reference, String nom,double prix,int DureeGarantie){
        super(reference, nom,prix);
        //t3ayet les attributs de la classe mere(produit) avec super
        this.DureeGarantie=DureeGarantie;
    }
    public void setDureeGarantie(int DureeGarantie){
        this.DureeGarantie=DureeGarantie;
    }
    public int getDureeGarantie(){
        return DureeGarantie;
    }
    public void afficher(){
        super.afficher();
        //t3ayet l afficher eli mawjouda f classe mere (produit) b super
        System.out.println("duree garantie : "+DureeGarantie);
    }

}
