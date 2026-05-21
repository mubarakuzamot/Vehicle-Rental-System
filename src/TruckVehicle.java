/**
 * TruckVehicle Interface - Additional contract for Truck specific attributes
 */
public interface TruckVehicle {
    double getCargoCapacity();
    String getTransmissionType();
    
    void setCargoCapacity(double capacity);
    void setTransmissionType(String transmission);
}