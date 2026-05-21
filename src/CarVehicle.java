/**
 * CarVehicle Interface - Additional contract for Car specific attributes
 */
public interface CarVehicle {
    int getNumberOfDoors();
    String getFuelType();
    
    void setNumberOfDoors(int doors);
    void setFuelType(String fuelType);
}