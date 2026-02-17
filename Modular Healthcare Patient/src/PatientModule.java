import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class PatientModule implements PortalModule {
    private final List<String> patientRecords = new ArrayList<>();

    @Override
    public String getLabel() { return "Patient Records"; }

    public void open(Scanner sc) {
        boolean back = false;
        while (!back) {
            System.out.println("\n[Patient Records Sub-Menu]");
            System.out.println("1. Add Patient\n2. List All\n0. Back");
            System.out.print("Select: ");
            
            String cmd = sc.nextLine();
            if (cmd.equals("1")) {
                System.out.print("Full Name: ");
                String name = sc.nextLine();
                patientRecords.add(name);
                System.out.println("Saved.");
            } else if (cmd.equals("2")) {
                System.out.println("Current Patients: " + patientRecords);
            } else if (cmd.equals("0")) {
                back = true;
            }
        }
    }
}