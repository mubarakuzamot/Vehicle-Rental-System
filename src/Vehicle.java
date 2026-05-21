/**
 * Vehicle Interface - Defines the common contract for all vehicles
 */
public interface Vehicle {
    String getMake();
    String getModel();
    int getYear();
    
    void setMake(String make);
    void setModel(String model);
    void setYear(int year);
    
    /** Displays all vehicle information - to be overridden by subclasses */
    void displayInfo();
}