/**
 * MotorVehicle Interface - Additional contract for Motorcycle specific attributes
 */
public interface MotorVehicle {
    int getNumberOfWheels();
    String getMotorcycleType();
    
    void setNumberOfWheels(int wheels);
    void setMotorcycleType(String type);
}