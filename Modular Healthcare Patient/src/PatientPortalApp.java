import java.util.*;

public class PatientPortalApp {
    // Registry of modular components
    private static final Map<Integer, PortalModule> modules = new TreeMap<>();
    private static final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        setupModules();
        
        boolean running = true;
        System.out.println("--- City Hospital: Patient Terminal v1.0 ---");

        while (running) {
            printMainMenu();
            try {
                int choice = Integer.parseInt(input.nextLine());
                
                if (choice == 0) {
                    running = false;
                    System.out.println("Shutting down system... Stay healthy.");
                } else if (modules.containsKey(choice)) {
                    // Navigate into the selected module
                    modules.get(choice).open(input);
                } else {
                    System.out.println("Invalid option. Try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: Please enter a valid number.");
            }
        }
    }

    private static void setupModules() {
        modules.put(1, new PatientModule());
        modules.put(2, new AppointmentModule());
        modules.put(3, new BillingModule());
    }

    private static void printMainMenu() {
        System.out.println("\nMAIN MENU");
        modules.forEach((key, mod) -> System.out.println(key + ". " + mod.getLabel()));
        System.out.println("0. Exit System");
        System.out.print("> ");
    }
}