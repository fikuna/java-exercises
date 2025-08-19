abstract class Vehicle {
    protected String brand;
    protected Engine engine;

    public Vehicle(String brand) {
        this.brand = brand;
    }
    
    public abstract void startEngine();
}

class Engine {
    protected int horsePower;
    
    public Engine(int horsePower) {
        this.horsePower = horsePower;
    }
}

class Car extends Vehicle {
    protected int numDoors;
    
    public Car(String brand, int numDoors) {
        super(brand);
        this.numDoors = numDoors;
    }
    
    
    public Car(String brand, int numDoors, Engine engine) {
        super(brand);
        this.numDoors = numDoors;
        this.engine = engine;
    }
    
    @Override
    public void startEngine() {
        System.out.println("Starting car with " + engine.horsePower + " horsepowers");
    }
}

class Bike extends Vehicle {
    protected boolean hasCarrier;
    
    public Bike(String brand, boolean hasCarrier) {
        super(brand);
        this.hasCarrier = hasCarrier;
    }
    
    
    public Bike(String brand, boolean hasCarrier, Engine engine) {
        super(brand);
        this.hasCarrier = hasCarrier;
        this.engine = engine;
    }
    
    @Override
    public void startEngine() {
        System.out.println("Starting bike with " + engine.horsePower + " horsepowers");
    }
}

class ElectricCar extends Car {
    protected int batteryCapacity;
    
    public ElectricCar(String brand, int numDoors, int batteryCapacity) {
        super(brand, numDoors);
        this.batteryCapacity = batteryCapacity;
    }
    
    
    public ElectricCar(String brand, int numDoors, int batteryCapacity, Engine engine) {
        super(brand, numDoors);
        this.batteryCapacity = batteryCapacity;
        this.engine = engine;
    }
    
    @Override
    public void startEngine() {
        System.out.println("Starting electric car silently with " + engine.horsePower + " horsepowers");
    }
}


public class Vehicles2 {
    public static void main(String[] args) {
        Engine carEngine = new Engine(150);
        Car myCar = new Car("Toyota", 4, carEngine);
        myCar.startEngine();
        
        Engine bikeEngine = new Engine(20);
        Bike myBike = new Bike("Yamaha", true, bikeEngine);
        myBike.startEngine();
        
        Engine electricCarEngine = new Engine(200);
        ElectricCar tesla = new ElectricCar("Tesla", 4, 75, electricCarEngine);
        tesla.startEngine();
    }
}

