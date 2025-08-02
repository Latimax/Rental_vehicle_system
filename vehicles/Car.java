package vehicles;

import services.Rentable;

// Car class extending Vehicle
public class Car extends Vehicle implements Rentable {
    // Constructor
    public Car(String brand, double baseRate) {
        super(brand, baseRate);
    }

    // Specify vehicle type
    @Override
    public String getVehicleType() {
        return "Car";
    }

    // Calculate rental cost: base rate
    @Override
    public double calculateRent(int days) {
        // Check if the number of days is greater than 0
        if (days > 0) {
            // Multiply baseRate by number of days
            double rent = baseRate * days;
            return rent;
        } else {
            // If days is 0 or less, rent is 0
            return 0.0;
        }
    }
}