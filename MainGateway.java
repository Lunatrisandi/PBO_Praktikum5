public class MainGateway {
    public static void main(String[] args) {
        // Upcasting ke Payment[]
        Payment[] payments = new Payment[2];
        payments[0] = new EWallet();   // Upcasting
        payments[1] = new CreditCard(); // Upcasting

        for (Payment p : payments) {
            p.process(100000); // Polymorphism berjalan

            // instanceof untuk validasi downcasting
            if (p instanceof EWallet) {
                EWallet ew = (EWallet) p; // Downcasting
                ew.inputPin();
            }
        }
    }
}
