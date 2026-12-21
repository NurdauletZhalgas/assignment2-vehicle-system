public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        setDoors(doors);
        setFuelType(fuelType);
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " car: key turned, " + fuelType.toLowerCase() + " engine started.");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " car: engine stopped, car parked.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Doors: " + doors);
        System.out.println("Fuel type: " + fuelType);
    }

    public int getDoors() {
        return doors;
    }

    public void setDoors(int doors) {
        if (doors <= 0) {
            throw new IllegalArgumentException("Doors must be positive");
        }
        this.doors = doors;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        if (fuelType == null || fuelType.isEmpty()) {
            throw new IllegalArgumentException("Fuel type cannot be empty");
        }
        this.fuelType = fuelType;
    }
}
