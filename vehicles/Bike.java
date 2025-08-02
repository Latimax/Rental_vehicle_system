package vehicles;

import services.Rentable;

// Bike class extending Vehicle
public class Bike extends Vehicle implements Rentable {
    // Constructor
    public Bike(String brand, double baseRate) {

        super(brand, baseRate);
    }

    // Specify vehicle type
    @Override
    public String getVehicleType() {
        return "Bike";
    }

    // Calculate rental cost: 10% discount for rentals over 5 days
    @Override
    public double calculateRent(int days) {
        // If the number of days is zero or negative, rent is 0
        if (days <= 0) {
            return 0.0;
        }

        // Set discount: if days > 5, apply 10% discount (i.e., use 0.9)
        double discount;
        if (days > 5) {
            discount = 0.9; // 10% discount
        } else {
            discount = 1.0; // No discount
        }

        // Calculate rent = baseRate * days * discount
        double rent = baseRate * days * discount;

        // Return the final rent
        return rent;
    }

}