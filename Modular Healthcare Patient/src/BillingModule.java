import java.util.Scanner;

class BillingModule implements PortalModule {
    @Override
    public String getLabel() { return "Billing & Payments"; }

    @Override
    public void open(Scanner sc) {
        System.out.println("\n--- Billing Records ---");
        System.out.print("Enter Patient ID for Invoice: ");
        String id = sc.nextLine();
        
        // Simulating a calculation
        double balance = new java.util.Random().nextDouble() * 500;
        System.out.printf("Outstanding Balance for [%s]: $%.2f%n", id, balance);
        
        System.out.print("Process payment? (y/n): ");
        if(sc.nextLine().equalsIgnoreCase("y")) {
            System.out.println("Payment successful. Receipt generated.");
        }
    }
}