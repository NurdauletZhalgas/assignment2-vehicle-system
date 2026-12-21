public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " motorcycle: start button pressed, engine roars.");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " motorcycle: engine stopped, side stand down.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        if (hasSidecar) {
            System.out.println("Sidecar: yes");
        } else {
            System.out.println("Sidecar: no");
        }
    }

    public boolean hasSidecar() {
        return hasSidecar;
    }

    public void setHasSidecar(boolean hasSidecar) {
        this.hasSidecar = hasSidecar;
    }
}
