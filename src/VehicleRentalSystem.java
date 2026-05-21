import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * Main Program - Interactive Vehicle Rental System
 * Demonstrates Interfaces, Multiple Interface Implementation, and Polymorphism
 */
public class VehicleRentalSystem {
    private static final List<Vehicle> vehicles = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=====================================");
        System.out.println("   CAR RENTAL VEHICLE MANAGEMENT");
        System.out.println("=====================================");

        boolean running = true;
        while (running) {
            displayMenu();
            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // consume newline

                switch (choice) {
                    case 1 -> addCar();
                    case 2 -> addMotorcycle();
                    case 3 -> addTruck();
                    case 4 -> displayAllVehicles();
                    case 5 -> {
                        System.out.println("Thank you for using the Vehicle Rental System!");
                        running = false;
                    }
                    default -> System.out.println("Invalid choice! Please select 1-5.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid number.");
                scanner.nextLine(); // clear invalid input
            }
        }
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n--- Menu ---");
        System.out.println("1. Add a Car");
        System.out.println("2. Add a Motorcycle");
        System.out.println("3. Add a Truck");
        System.out.println("4. Display All Vehicles");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void addCar() {
        try {
            System.out.print("Enter Make: ");
            String make = scanner.nextLine();
            System.out.print("Enter Model: ");
            String model = scanner.nextLine();
            System.out.print("Enter Year: ");
            int year = scanner.nextInt();
            System.out.print("Enter Number of Doors: ");
            int doors = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter Fuel Type (petrol/diesel/electric): ");
            String fuel = scanner.nextLine();

            Car car = new Car(make, model, year, doors, fuel);
            vehicles.add(car);
            System.out.println("Car added successfully!");
            car.displayInfo();
        } catch (Exception e) {
            System.out.println("Error adding car. Please check your input.");
            scanner.nextLine();
        }
    }

    private static void addMotorcycle() {
        try {
            System.out.print("Enter Make: ");
            String make = scanner.nextLine();
            System.out.print("Enter Model: ");
            String model = scanner.nextLine();
            System.out.print("Enter Year: ");
            int year = scanner.nextInt();
            System.out.print("Enter Number of Wheels: ");
            int wheels = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter Motorcycle Type (sport/cruiser/off-road): ");
            String type = scanner.nextLine();

            Motorcycle moto = new Motorcycle(make, model, year, wheels, type);
            vehicles.add(moto);
            System.out.println("Motorcycle added successfully!");
            moto.displayInfo();
        } catch (Exception e) {
            System.out.println("Error adding motorcycle. Please check your input.");
            scanner.nextLine();
        }
    }

    private static void addTruck() {
        try {
            System.out.print("Enter Make: ");
            String make = scanner.nextLine();
            System.out.print("Enter Model: ");
            String model = scanner.nextLine();
            System.out.print("Enter Year: ");
            int year = scanner.nextInt();
            System.out.print("Enter Cargo Capacity (tons): ");
            double capacity = scanner.nextDouble();
            scanner.nextLine();
            System.out.print("Enter Transmission Type (manual/automatic): ");
            String trans = scanner.nextLine();

            Truck truck = new Truck(make, model, year, capacity, trans);
            vehicles.add(truck);
            System.out.println("Truck added successfully!");
            truck.displayInfo();
        } catch (Exception e) {
            System.out.println("Error adding truck. Please check your input.");
            scanner.nextLine();
        }
    }

    private static void displayAllVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles added yet.");
            return;
        }
        System.out.println("\n=== All Vehicles in Fleet ===");
        // Polymorphism in action
        for (Vehicle v : vehicles) {
            v.displayInfo();
        }
    }
}