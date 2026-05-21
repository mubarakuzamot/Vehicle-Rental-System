/**
 * Car class implements Vehicle and CarVehicle interfaces
 */
public class Car implements Vehicle, CarVehicle {
    private String make;
    private String model;
    private int year;
    private int numberOfDoors;
    private String fuelType;

    public Car(String make, String model, int year, int doors, String fuelType) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.numberOfDoors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public String getMake() { return make; }
    @Override
    public String getModel() { return model; }
    @Override
    public int getYear() { return year; }
    @Override
    public int getNumberOfDoors() { return numberOfDoors; }
    @Override
    public String getFuelType() { return fuelType; }

    @Override
    public void setMake(String make) { this.make = make; }
    @Override
    public void setModel(String model) { this.model = model; }
    @Override
    public void setYear(int year) { this.year = year; }
    @Override
    public void setNumberOfDoors(int doors) { this.numberOfDoors = doors; }
    @Override
    public void setFuelType(String fuelType) { this.fuelType = fuelType; }

    @Override
    public void displayInfo() {
        System.out.println("\n=== Car Details ===");
        System.out.println("Make: " + make);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Doors: " + numberOfDoors);
        System.out.println("Fuel Type: " + fuelType);
    }
}