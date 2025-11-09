// Parent Class
class Vehicle {
    void run() {
        System.out.println("Vehicle is running");
    }
}

// Child Class 1
class Bike extends Vehicle {
    @Override
    void run() {
        System.out.println("Bike is running");
    }
}

// Child Class 2
class Car extends Vehicle {
    @Override
    void run() {
        System.out.println("Car is running");
    }
}

// Main Class
public class task9{
    public static void main(String[] args) {

        Vehicle v;  // Reference of parent class

        v = new Bike();   // Vehicle reference pointing to Bike object
        v.run();          // Calls Bike's run()

        v = new Car();    // Vehicle reference pointing to Car object
        v.run();          // Calls Car's run()
    }
}

