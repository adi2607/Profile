import java.util.Scanner;

// Abstract base class Car
abstract class Car {
    String model;
    boolean isAvailable;

    public Car(String model, boolean isAvailable) {
        this.model = model;
        this.isAvailable = isAvailable;
    }

    public boolean checkAvailability() {
        return isAvailable;
    }

    // Abstract method for rental calculation
    public abstract double calculateRentalCost(int days);
}

// Subclass LuxuryCar that extends Car
class LuxuryCar extends Car {
    public LuxuryCar(String model, boolean isAvailable) {
        super(model, isAvailable);
    }

    @Override
    public double calculateRentalCost(int days) {
        return days * 100; // Assume a fixed rate for luxury cars
    }
}

// Rental class
class Rental {
    Car car;
    int days;

    public Rental(Car car, int days) {
        this.car = car;
        this.days = days;
    }

    public double getTotalCost() {
        if (car.checkAvailability()) {
            return car.calculateRentalCost(days);
        } else {
            System.out.println("Car is not available.");
            return 0;
        }
    }
}

// Customer class
class Customer {
    String name;

    public Customer(String name) {
        this.name = name;
    }

    public void rentCar(Rental rental) {
        System.out.println("Total rental cost for " + name + ": " + rental.getTotalCost());
    }
}

// Main class to demonstrate functionality
public class CarRentalAgency {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your name: ");
        String name = scanner.nextLine();
        Customer customer = new Customer(name);

        System.out.println("Enter car model: ");
        String model = scanner.nextLine();

        System.out.println("Is the car available? (true/false): ");
        boolean isAvailable = scanner.nextBoolean();

        Car car = new LuxuryCar(model, isAvailable);

        System.out.println("Enter number of rental days: ");
        int days = scanner.nextInt();

        Rental rental = new Rental(car, days);
        customer.rentCar(rental);

        scanner.close();
    }
}
