// Abstract parent class for all vehicles
public abstract class Vehicle {
    protected String brand;
    protected int year;

    public Vehicle(String brand, int year) {
        setBrand(brand);
        setYear(year);
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        if (brand == null || brand.isEmpty()) {
            throw new IllegalArgumentException("Brand cannot be empty");
        }
        this.brand = brand;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        // first car was made in 1886
        if (year < 1886) {
            throw new IllegalArgumentException("Year is not valid");
        }
        this.year = year;
    }
}
