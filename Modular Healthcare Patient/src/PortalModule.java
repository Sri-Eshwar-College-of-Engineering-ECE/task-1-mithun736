import java.util.Scanner;

interface PortalModule {
    String getLabel(); // Name shown in main menu
    void open(Scanner sc); // Entry point for the module
}