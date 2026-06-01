public interface Payable {
    void payer(double montant);
    public default void displayInfo(){
        System.out.println("c'est une méthode concrète dans une interface");
    }

    public static void display(){
        System.out.println("c'est une méthode concrète dans une interface");
    }
}
