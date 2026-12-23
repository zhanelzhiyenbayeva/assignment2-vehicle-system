public abstract class Vehicle {

    protected String brand;
    protected int year;
    private Driver driver;

    // Constructor
    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    // Assign a driver
    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    // Display driver information
    public void displayDriver() {
        if (driver != null) {
            driver.displayDriverInfo();
        } else {
            System.out.println("No driver assigned.");
        }
    }

    // Abstract methods
    public abstract void startEngine();

    public abstract void stopEngine();

    // Concrete method
    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
    }
}
