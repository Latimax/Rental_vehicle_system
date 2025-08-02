package vehicles;

// I created this abstract class to represent a generic Vehicle
public abstract class Vehicle implements Comparable<Vehicle> {
    protected String brand; // Vehicle brand
    protected double baseRate; // Daily rental rate
    protected boolean isAvailable; // Availability status

    // Constructor
    public Vehicle(String brand, double baseRate) {
        this.brand = brand;
        this.baseRate = baseRate;
        this.isAvailable = true;
    }

    // Getters
    public String getBrand() {
        return brand;
    }

    public double getBaseRate() {
        return baseRate;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    // Set availability
    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    // Abstract method for vehicle type
    public abstract String getVehicleType();

    // Compare vehicles by base rate for sorting
    @Override
    public int compareTo(Vehicle other) {
        return Double.compare(this.baseRate, other.baseRate);
    }

    // String representation
    @Override
    public String toString() {
        return String.format("%s (%s) - N%.2f/day, %s",
                brand, getVehicleType(), baseRate, isAvailable ? "Available" : "Rented");
    }
}