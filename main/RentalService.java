package main;

import vehicles.*;
import services.Rentable;
import java.util.Arrays;
import java.util.Scanner;

// Main class to manage vehicle rentals with a menu-driven interface
public class RentalService {
    public static void main(String[] args) {
        // Create array of vehicles
        Vehicle[] vehicles = {
            new Car("Toyota", 20000.0),
            new Bike("Daylong", 5000.0),
            new Truck("Ford", 7000.0)
        };

        Scanner scanner = new Scanner(System.in);

        //A variable that check if the software should continue running
        boolean runningApp = true;

        // Main menu loop
        while (runningApp) {
            // Display menu options
            System.out.println("\nRental System Menu:");
            System.out.println("1. Check Vehicle Availability");
            System.out.println("2. Rent a Vehicle");
            System.out.println("3. Sort and Display Vehicles by Rate");
            System.out.println("0. Exit");
            System.out.print("Choose an option (0-3): ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 0 and 3.");
                continue;
            }

            switch (choice) {
                case 1:
                    // Check and display availability of all vehicles
                    System.out.println("\nVehicle Availability:");
                    for (Vehicle v : vehicles) {
                        System.out.println(v);
                    }
                    break;

                case 2:
                    // Rent a vehicle
                    System.out.print("\nEnter rental days: ");
                    int days;
                    try {
                        days = Integer.parseInt(scanner.nextLine());
                        if (days <= 0) {
                            System.out.println("Enter a positive number.");
                            continue;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input for days.");
                        continue;
                    }

                    // Display available vehicles and their rental costs
                    System.out.println("\nAvailable Vehicles and Costs for " + days + " days:");
                    boolean hasAvailable = false;
                    for (Vehicle v : vehicles) {
                        if (v.isAvailable()) {
                            hasAvailable = true;
                            Rentable rentable = (Rentable) v;
                            double cost = rentable.calculateRent(days);
                            System.out.printf("%s (%s): N%.2f%n",
                                    v.getBrand(), v.getVehicleType(), cost);
                        }
                    }

                    if (!hasAvailable) {
                        System.out.println("No vehicles available for rent.");
                        continue;
                    }

                    // Prompt to rent the first available vehicle
                    System.out.print("Rent first available vehicle? (y/n): ");
                    if (scanner.nextLine().equalsIgnoreCase("y")) {
                        for (Vehicle v : vehicles) {
                            if (v.isAvailable()) {
                                v.setAvailable(false);
                                System.out.println("Rented: " + v);
                                break;
                            }
                        }
                    }
                    break;

                case 3:
                    // Sort and display vehicles by base rate
                    Arrays.sort(vehicles);
                    System.out.println("\nVehicles (sorted by rate):");
                    for (Vehicle v : vehicles) {
                        System.out.println(v);
                    }
                    break;

                case 0:
                    // Exit the application
                    runningApp = false;
                    System.out.println("Exiting Rental System. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Please choose 0-3.");
            }
        }

        scanner.close();
    }
}