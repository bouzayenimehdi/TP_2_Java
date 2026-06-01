public class CommandeNormale extends Commande implements Payable{
    public CommandeNormale(String numero,double montant){
        super(numero,montant);
    }
    @Override
    public double calculerTotal() {
        return montant;

    }


    @Override
    public void payer(double montant) {
        System.out.println("payement commande normale : "+montant);

    }
}
