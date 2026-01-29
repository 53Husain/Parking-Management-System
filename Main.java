import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Login login = new Login();

        System.out.println("===== PARKING MANAGEMENT SYSTEM =====");

        if (!login.adminLogin(sc)) {
            System.out.println("Invalid login. Exiting...");
            return;
        }

        ParkingService service = new ParkingService();
        int choice;

        do {
            System.out.println("1. Vehicle Entry");
            System.out.println("2. Vehicle Exit");
            System.out.println("3. View Parked Vehicles");
            System.out.println("4. Search Vehicle");
            System.out.println("5. Daily Revenue Report");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    service.vehicleEntry(sc);
                    break;
                case 2:
                    service.vehicleExit(sc);
                    break;
                case 3:
                    service.viewVehicles();
                    break;
                case 4:
                    service.searchVehicle(sc);
                    break;
                case 5:
                    service.dailyRevenueReport();
                     break;
                case 6:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 6);
    }
}
