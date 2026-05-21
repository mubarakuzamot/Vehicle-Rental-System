/**
 * Truck class implements Vehicle and TruckVehicle interfaces
 */
public class Truck implements Vehicle, TruckVehicle {
    private String make;
    private String model;
    private int year;
    private double cargoCapacity;
    private String transmissionType;

    public Truck(String make, String model, int year, double capacity, String transmission) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.cargoCapacity = capacity;
        this.transmissionType = transmission;
    }

    @Override
    public String getMake() { return make; }
    @Override
    public String getModel() { return model; }
    @Override
    public int getYear() { return year; }
    @Override
    public double getCargoCapacity() { return cargoCapacity; }
    @Override
    public String getTransmissionType() { return transmissionType; }

    @Override
    public void setMake(String make) { this.make = make; }
    @Override
    public void setModel(String model) { this.model = model; }
    @Override
    public void setYear(int year) { this.year = year; }
    @Override
    public void setCargoCapacity(double capacity) { this.cargoCapacity = capacity; }
    @Override
    public void setTransmissionType(String transmission) { this.transmissionType = transmission; }

    @Override
    public void displayInfo() {
        System.out.println("\n=== Truck Details ===");
        System.out.println("Make: " + make);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.printf("Cargo Capacity: %.2f tons%n", cargoCapacity);
        System.out.println("Transmission: " + transmissionType);
    }
}