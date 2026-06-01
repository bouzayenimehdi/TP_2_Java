public class CommandeExpress extends Commande implements Payable {
    public CommandeExpress(String numero,double montant){
        super(numero,montant);
    }
    @Override
    public double calculerTotal() {
        return montant+20;
    }

    @Override
    public void payer(double montant) {
        System.out.println("payement commande express : "+montant);

    }
}
//iterface naaytelha b implements