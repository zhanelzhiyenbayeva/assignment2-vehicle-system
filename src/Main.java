public class Main {

    public static void main(String[] args) {

        // Create vehicles
        Car car = new Car("Toyota", 2024, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Honda", 2023, false);
        Truck truck = new Truck("Volvo", 2022, 12.5, 3);

        // Create drivers
        Driver driver1 = new Driver("Ali", "DL001");
        Driver driver2 = new Driver("Sara", "DL002");

        // Assign drivers to vehicles
        car.setDriver(driver1);
        motorcycle.setDriver(driver2);
        truck.setDriver(driver1);

        // Create an array of vehicles
        Vehicle[] vehicles = {car, motorcycle, truck};

        // Display vehicle and driver information
        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.displayDriver();
            vehicle.stopEngine();

            System.out.println("--------------------");
        }
    }
}
