public class Driver {

    private String name;
    private String licenseNumber;

    // Constructor
    public Driver(String name, String licenseNumber) {
        this.name = name;
        this.licenseNumber = licenseNumber;
    }

    // Display driver information
    void displayDriverInfo() {
        System.out.println("Driver name: " + name);
        System.out.println("License number: " + licenseNumber);
    }
}
