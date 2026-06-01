import java.util.ArrayList;

public class VehicleTracker {

    private static ArrayList<String> vehicles =
            new ArrayList<>();

    public static void addVehicle(String vehicleNo) {

        vehicles.add(vehicleNo);
    }

    public static void removeVehicle(String vehicleNo) {

        vehicles.remove(vehicleNo);
    }

    public static int getCount() {

        return vehicles.size();
    }

    public static String getVehicles() {

        if (vehicles.isEmpty()) {
            return "No Vehicles Available";
        }

        String result = "";

        for (String vehicle : vehicles) {

            result += vehicle + "\n";
        }

        return result;
    }
}