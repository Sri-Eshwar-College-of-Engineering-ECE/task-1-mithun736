import java.util.Scanner;
class AppointmentModule implements PortalModule {
    @Override
    public String getLabel() { return "Scheduling"; }

    public void open(Scanner sc) {
        System.out.println("\n[Scheduling Module]");
        System.out.print("Enter Date (DD/MM): ");
        String date = sc.nextLine();
        System.out.print("Doctor Name: ");
        String doc = sc.nextLine();
        
        System.out.println("Success: Appointment confirmed with Dr. " + doc + " for " + date);
    }
}