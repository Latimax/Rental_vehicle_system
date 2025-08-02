package vehicles;

import services.Rentable;

// Truck class extending Vehicle
public class Truck extends Vehicle implements Rentable {
    // Constructor
    public Truck(String brand, double baseRate) {
        super(brand, baseRate);
    }

    // Specify vehicle type
    @Override
    public String getVehicleType() {
        return "Truck";
    }

    // Calculate rental cost: base rate + $20 surcharge
    @Override
    public double calculateRent(int days) {
        // Check if the number of days is greater than 0
        if (days > 0) {
            // Add 20.0 to the baseRate and multiply by the number of days
            double rent = (baseRate + 20.0) * days;
            return rent;
        } else {
            // If days is 0 or less, rent is 0
            return 0.0;
        }
    }
}