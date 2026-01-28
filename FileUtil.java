import java.io.*;
import java.util.*;

public class FileUtil {

    public static void writeToFile(String fileName, String data) {
        try (FileWriter fw = new FileWriter(fileName, true)) {
            fw.write(data + "\n");
        } catch (IOException e) {
            System.out.println("File error");
        }
    }

    public static void readFile(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null)
                System.out.println(line);
        } catch (IOException e) {
            System.out.println("File error");
        }
    }
    // ADD inside FileUtil class
public static String getVehicleDetails(String vehicleNumber) {
    try (BufferedReader br = new BufferedReader(new FileReader("vehicles.txt"))) {
        String line;
        while ((line = br.readLine()) != null) {
            String[] data = line.split(",");
            if (data[0].equalsIgnoreCase(vehicleNumber)) {
                return line; // number,type,slot,entryTime
            }
        }
    } catch (IOException e) {
    }
    return null;
}


    public static boolean vehicleExists(String vehicleNumber) {
        try (BufferedReader br = new BufferedReader(new FileReader("vehicles.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data[0].equalsIgnoreCase(vehicleNumber)) {
                    return true;
                }
            }
        } catch (IOException e) {
        }
        return false;
    }

    // ✅ NEW METHOD: REMOVE VEHICLE
    public static boolean removeVehicle(String vehicleNumber) {
        boolean found = false;
        List<String> updatedList = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("vehicles.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (!data[0].equalsIgnoreCase(vehicleNumber)) {
                    updatedList.add(line);
                } else {
                    found = true;
                }
            }
        } catch (IOException e) {
            return false;
        }

        try (FileWriter fw = new FileWriter("vehicles.txt")) {
            for (String l : updatedList) {
                fw.write(l + "\n");
            }
        } catch (IOException e) {
            return false;
        }

        return found;
    }
}
