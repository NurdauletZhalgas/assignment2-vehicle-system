public class Truck extends Vehicle {
    private double capacity; // in tons
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        setCapacity(capacity);
        setNumAxles(numAxles);
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " truck: diesel engine warming up, air brakes charged.");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " truck: engine stopped, parking brake on.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Capacity: " + capacity + " tons");
        System.out.println("Axles: " + numAxles);
    }

    public double getCapacity() {
        return capacity;
    }

    public void setCapacity(double capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.capacity = capacity;
    }

    public int getNumAxles() {
        return numAxles;
    }

    public void setNumAxles(int numAxles) {
        if (numAxles <= 0) {
            throw new IllegalArgumentException("Number of axles must be positive");
        }
        this.numAxles = numAxles;
    }
}
