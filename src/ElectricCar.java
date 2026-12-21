// Bonus: multi-level inheritance (ElectricCar -> Car -> Vehicle)
public class ElectricCar extends Car {
    private double batteryCapacity; // in kWh
    private int range; // in km

    public ElectricCar(String brand, int year, int doors, double batteryCapacity, int range) {
        super(brand, year, doors, "Electric");
        setBatteryCapacity(batteryCapacity);
        setRange(range);
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " electric car: motor on silently, " + range + " km of range ready.");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " electric car: motor off, regenerative braking finished.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Battery: " + batteryCapacity + " kWh");
        System.out.println("Range: " + range + " km");
    }

    // only electric cars have this method
    public void chargeBattery() {
        System.out.println(brand + " electric car: charging " + batteryCapacity + " kWh battery to 100%.");
    }

    public double getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(double batteryCapacity) {
        if (batteryCapacity <= 0) {
            throw new IllegalArgumentException("Battery capacity must be positive");
        }
        this.batteryCapacity = batteryCapacity;
    }

    public int getRange() {
        return range;
    }

    public void setRange(int range) {
        if (range <= 0) {
            throw new IllegalArgumentException("Range must be positive");
        }
        this.range = range;
    }
}
