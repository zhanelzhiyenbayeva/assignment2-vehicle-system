# Assignment 2 — Vehicle Management System

## 1. Project Overview

The Vehicle Management System is a Java application developed to demonstrate the main principles of Object-Oriented Programming (OOP).

The program manages different types of vehicles, assigns drivers to them, and displays their information.

### OOP Concepts Used

- **Inheritance:** Car, Motorcycle, and Truck inherit from the Vehicle class.
- **Abstraction:** Vehicle is an abstract class with abstract and concrete methods.
- **Encapsulation:** Private and protected access modifiers are used to control access to fields.
- **Polymorphism:** Different vehicle types are stored in a single Vehicle array.
- **Method Overriding:** Each subclass provides its own implementation of inherited methods.
- **Aggregation:** One driver can be associated with multiple vehicles.
- **HAS-A Relationship:** Each vehicle contains a reference to a Driver object.

## 2. Class Hierarchy

### Vehicle.java

The abstract superclass of all vehicle types.

Fields:

- `brand` — String
- `year` — int
- `driver` — Driver

Methods:

- `startEngine()` — abstract method.
- `stopEngine()` — abstract method.
- `displayInfo()` — displays vehicle information.
- `setDriver()` — assigns a driver to a vehicle.
- `displayDriver()` — displays driver information with a null check.

### Car.java

A subclass of Vehicle representing a car.

Additional fields:

- `doors` — int
- `fuelType` — String

Overrides `startEngine()`, `stopEngine()`, and `displayInfo()`.

### Motorcycle.java

A subclass of Vehicle representing a motorcycle.

Additional field:

- `hasSidecar` — boolean

Overrides `startEngine()`, `stopEngine()`, and `displayInfo()`.

### Truck.java

A subclass of Vehicle representing a truck.

Additional fields:

- `capacity` — double
- `numAxles` — int

Overrides `startEngine()`, `stopEngine()`, and `displayInfo()`.

### Driver.java

Represents a driver associated with a vehicle.

Fields:

- `name` — String
- `licenseNumber` — String

Method:

- `displayDriverInfo()` — displays the driver's information.

### Main.java

The main class creates vehicles and drivers, assigns drivers to vehicles, stores vehicles in an array, and processes them using an enhanced for loop.

## 3. Access Modifiers

| Modifier | Usage |
|---|---|
| private | Protects fields from direct external access. |
| protected | Allows access to Vehicle fields within the package and subclasses. |
| public | Allows access to constructors and public methods. |
| default | Allows access to displayDriverInfo() within the same package. |

## 4. Association

The Vehicle class contains a Driver reference, demonstrating a HAS-A relationship.

Drivers are created independently and assigned to vehicles using the setDriver() method. The same driver can be assigned to multiple vehicles, demonstrating aggregation.

Although the assignment describes the Vehicle–Driver relationship as composition, the implemented shared-driver relationship is technically aggregation because drivers can exist independently of vehicles.

## 5. How to Compile and Run

### Using IntelliJ IDEA

1. Open the project in IntelliJ IDEA.
2. Open Main.java.
3. Click the Run button.
4. View the results in the console.

### Using the Terminal

Open the terminal in the project directory and execute:

```bash
cd src
javac *.java
java Main
```

## 6. Testing

The program was tested to verify:

- Correct creation of Car, Motorcycle, and Truck objects.
- Constructor chaining using the super keyword.
- Correct execution of overridden methods.
- Driver assignment and shared driver references.
- Processing different vehicle types in a single array.
- Safe handling of missing drivers using a null check.

The main program completed successfully with exit code 0.

## 7. Screenshots

### Program Output

![Program Output](docs/screenshots/output.png)

## 8. Reflection

This assignment helped me understand inheritance, abstraction, and polymorphism. Inheritance simplified the program by allowing subclasses to reuse common fields and methods from the Vehicle class. Method overriding allowed each vehicle type to have its own behavior.

The main challenge was understanding the difference between protected and default access modifiers, as well as composition and aggregation. I also learned how to use the super keyword, work with arrays of different object types, and prevent null reference errors.