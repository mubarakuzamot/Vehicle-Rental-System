/**
 * Motorcycle class implements Vehicle and MotorVehicle interfaces
 */
public class Motorcycle implements Vehicle, MotorVehicle {
    private String make;
    private String model;
    private int year;
    private int numberOfWheels;
    private String motorcycleType;

    public Motorcycle(String make, String model, int year, int wheels, String type) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.numberOfWheels = wheels;
        this.motorcycleType = type;
    }

    @Override
    public String getMake() { return make; }
    @Override
    public String getModel() { return model; }
    @Override
    public int getYear() { return year; }
    @Override
    public int getNumberOfWheels() { return numberOfWheels; }
    @Override
    public String getMotorcycleType() { return motorcycleType; }

    @Override
    public void setMake(String make) { this.make = make; }
    @Override
    public void setModel(String model) { this.model = model; }
    @Override
    public void setYear(int year) { this.year = year; }
    @Override
    public void setNumberOfWheels(int wheels) { this.numberOfWheels = wheels; }
    @Override
    public void setMotorcycleType(String type) { this.motorcycleType = type; }

    @Override
    public void displayInfo() {
        System.out.println("\n=== Motorcycle Details ===");
        System.out.println("Make: " + make);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Wheels: " + numberOfWheels);
        System.out.println("Type: " + motorcycleType);
    }
}