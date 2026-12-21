public class Main {
    public static void main(String[] args) {
        Driver aidar = new Driver("Aidar Nurlanov", "KZ102938");
        Driver dana = new Driver("Dana Serikova", "KZ564738");

        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Ural", 2021, true);
        Truck truck = new Truck("Volvo", 2019, 25.0, 3);
        ElectricCar electricCar = new ElectricCar("Tesla", 2024, 4, 75.0, 510);

        // one driver can drive several vehicles
        car.setDriver(aidar);
        truck.setDriver(aidar);
        electricCar.setDriver(dana);
        // motorcycle has no driver to check null handling

        Vehicle[] vehicles = {car, motorcycle, truck, electricCar};

        System.out.println("===== Vehicle Management System =====");
        for (Vehicle v : vehicles) {
            System.out.println("----------------------------");
            v.startEngine();
            v.displayInfo();
            if (v instanceof ElectricCar) {
                ((ElectricCar) v).chargeBattery();
            }
            v.stopEngine();
            v.displayDriver();
        }

        System.out.println("----------------------------");
        System.out.println("Car and truck have the same driver: " + (car.getDriver() == truck.getDriver()));
        System.out.println("Motorcycle has a driver: " + motorcycle.hasDriver());
    }
}
