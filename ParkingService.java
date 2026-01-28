import java.util.Scanner;

public class ParkingService {

    // ================= VEHICLE ENTRY =================
   public void vehicleEntry(Scanner sc) {
    System.out.print("Enter vehicle number: ");
    String number = sc.nextLine().trim();

    if (FileUtil.vehicleExists(number)) {
        System.out.println("❌ Vehicle already parked. Same number not allowed.");
        return;
    }

    if (ParkingSlot.isFull()) {
        System.out.println("❌ Parking is FULL. No slots available.");
        return;
    }

    System.out.print("Enter vehicle type (Car/Bike): ");
    String type = sc.nextLine().trim();

    if (!type.equalsIgnoreCase("Car") && !type.equalsIgnoreCase("Bike")) {
        System.out.println("❌ Invalid vehicle type.");
        return;
    }

    long entryTime = System.currentTimeMillis();
    String slot = ParkingSlot.assignSlot();

    FileUtil.writeToFile(
            "vehicles.txt",
            number + "," + type + "," + slot + "," + entryTime
    );

    System.out.println("✅ Vehicle parked successfully!");
    System.out.println("📍 Slot Assigned: " + slot);
    System.out.println("🅿 Available Slots: " + ParkingSlot.getAvailableSlots());
}


// ================= SEARCH VEHICLE =================
public void searchVehicle(Scanner sc) {
    System.out.print("Enter vehicle number to search: ");
    String number = sc.nextLine().trim();

    String vehicleData = FileUtil.getVehicleDetails(number);

    if (vehicleData == null) {
        System.out.println("❌ Vehicle not found in parking.");
        return;
    }

    String[] data = vehicleData.split(",");
    String type = data[1];
    String slot = data[2];
    long entryTime = Long.parseLong(data[3]);

    System.out.println("✅ Vehicle Found!");
    System.out.println("🚗 Vehicle Number: " + number);
    System.out.println("📌 Type: " + type);
    System.out.println("🅿 Slot: " + slot);
    System.out.println("⏱ Entry Time (ms): " + entryTime);
}


    // ================= VEHICLE EXIT =================
    public void vehicleExit(Scanner sc) {
        System.out.print("Enter vehicle number: ");
        String number = sc.nextLine().trim();

        // Get vehicle details
        String vehicleData = FileUtil.getVehicleDetails(number);
        if (vehicleData == null) {
            System.out.println("❌ Vehicle not found in parking.");
            return;
        }

        String[] data = vehicleData.split(",");
        String type = data[1];
        long entryTime = Long.parseLong(data[3]);

        long exitTime = System.currentTimeMillis();
        long durationMs = exitTime - entryTime;

        // Convert milliseconds to hours (minimum 1 hour)
        long hours = durationMs / (1000 * 60 * 60);
        if (hours == 0) hours = 1;

        int rate = type.equalsIgnoreCase("Car") ? 50 : 20;
        int fee = (int) (hours * rate);

        // Remove vehicle after exit
        FileUtil.removeVehicle(number);

        ParkingSlot.freeSlot();


        // Save bill
        FileUtil.writeToFile(
                "bills.txt",
                number + "," + type + "," + hours + "hrs,₹" + fee
        );

        System.out.println("✅ Vehicle exited successfully");
        System.out.println("⏱ Parked Time: " + hours + " hour(s)");
        System.out.println("💰 Total Fee: ₹" + fee);
    }

    // ================= VIEW PARKED VEHICLES =================
    public void viewVehicles() {
        System.out.println("\n--- 🚗 Parked Vehicles ---");
        FileUtil.readFile("vehicles.txt");
    }
}
