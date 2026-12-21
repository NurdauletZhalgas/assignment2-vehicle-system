# Assignment 2: Vehicle Management System

A Java console program that works with different types of vehicles and their drivers. It was made for Assignment 2 to practice inheritance, abstract classes, method overriding and composition.

## A. Project Overview

The program has an abstract `Vehicle` class and several types of vehicles that extend it: `Car`, `Motorcycle`, `Truck` and `ElectricCar`. Every vehicle has a brand, a year and can have a `Driver`. Each type starts and stops its engine in its own way and shows its own info.

In `Main` I create two drivers and four vehicles, assign the drivers, put all vehicles in one `Vehicle[]` array and go through it with a loop. For each vehicle the program starts the engine, shows the info, stops the engine and shows the driver.

How the topics are used:

- **Inheritance**: `Car`, `Motorcycle` and `Truck` extend `Vehicle`. `ElectricCar` extends `Car` (multi-level).
- **Abstraction**: `Vehicle` is abstract and has abstract methods `startEngine()` and `stopEngine()`, so every subclass has to write its own version.
- **Composition / aggregation**: every `Vehicle` has a `Driver` field. One driver (Aidar) drives two vehicles at the same time.
- **Encapsulation**: fields are `private` or `protected`, values are checked in the setters.

## B. Class Hierarchy

![UML diagram](docs/uml-diagram.png)

```
Vehicle (abstract)
├── Car
│   └── ElectricCar
├── Motorcycle
└── Truck

Vehicle has a Driver
```

`Car`, `Motorcycle` and `Truck` inherit from `Vehicle` directly. `ElectricCar` inherits from `Car` directly and from `Vehicle` indirectly (through `Car`), so an `ElectricCar` is also a `Car` and a `Vehicle`.

### Vehicle

Abstract superclass. Fields: `brand`, `year` (protected) and `driver` (private).

- Constructor `Vehicle(String brand, int year)` sets the fields through the setters, so wrong values are not allowed (empty brand, year before 1886).
- Abstract methods: `startEngine()`, `stopEngine()`.
- Concrete methods: `displayInfo()` prints brand and year, `displayDriver()` prints the driver or "No driver assigned" if there is no driver.
- `hasDriver()` returns true if the vehicle has a driver.
- Getters and setters for brand, year and driver.

### Subclasses

| Class | Parent | Own fields |
|---|---|---|
| `Car` | `Vehicle` | `doors`, `fuelType` |
| `Motorcycle` | `Vehicle` | `hasSidecar` |
| `Truck` | `Vehicle` | `capacity` (tons), `numAxles` |
| `ElectricCar` | `Car` | `batteryCapacity` (kWh), `range` (km) |

Every constructor calls `super(...)` first, and every class has getters and setters for its fields (the setters check the values). `ElectricCar` calls the `Car` constructor and passes `"Electric"` as the fuel type, and `Car` calls the `Vehicle` constructor.

### Overridden methods

- `startEngine()` and `stopEngine()` are overridden in every subclass, so each vehicle prints its own message. `ElectricCar` overrides them again because an electric car doesn't have a normal engine.
- `displayInfo()` is overridden in every subclass. It calls `super.displayInfo()` first to print brand and year and then prints the subclass fields.
- `ElectricCar` also has its own method `chargeBattery()`. In the loop I check `v instanceof ElectricCar` and cast it to call this method.

### Driver

`Driver` has `name` and `licenseNumber` (private, can't be empty) and the method `displayDriverInfo()`.

The driver is created separately from the vehicles and is passed with `setDriver()`. The same `Driver` object is used for the car and the truck, so one driver is linked to many vehicles (aggregation). The motorcycle has no driver, and the program prints "No driver assigned" instead of crashing.

### Access modifiers

- `private`: most fields and the `driver` field, so they can only be changed through methods.
- `protected`: `brand` and `year` in `Vehicle`, so subclasses can use them in their messages.
- default (no modifier): `hasDriver()`, it is only used inside the package by `Main`.
- `public`: classes, constructors and methods that other classes need.

## C. How to Compile and Run

```bash
cd src
javac *.java
java Main
```

Or open the project in IntelliJ IDEA and run `Main`.

## D. Screenshots

Output of `Main` in IntelliJ IDEA (part 1 and part 2):

![Program output part 1](docs/screenshots/program-output-1.png)

![Program output part 2](docs/screenshots/program-output-2.png)

## Testing

I tested the program by running `Main` and checking the output:

- every subclass prints its own engine messages and its own fields
- brand and year are shown for every vehicle, so `super(brand, year)` works
- the array stores 4 different types and the loop runs without errors
- the car and the truck have the same driver (`car.getDriver() == truck.getDriver()` is `true`)
- the motorcycle without a driver prints "No driver assigned"
- I also tried wrong values (empty brand, year 1700, negative capacity) and got an `IllegalArgumentException`

## Bonus

- UML class diagram: `docs/uml-diagram.png`
- Multi-level inheritance: `ElectricCar` → `Car` → `Vehicle`

## E. Reflection

Inheritance made the code shorter. Brand, year and the driver are written once in `Vehicle`, and the subclasses only add their own fields. When I added `ElectricCar`, I only needed to write the battery part, because everything else came from `Car` and `Vehicle`. Making `Vehicle` abstract was also useful, because if I forget to write `startEngine()` in a new subclass, the code doesn't compile.

Method overriding is what makes the loop in `Main` work. I call the same methods on every element of the `Vehicle[]` array, but each object runs its own version. With `super.displayInfo()` I didn't have to copy the brand and year printing into every class. The hardest part was the access modifiers. In my first version I made `driver` protected, but then I found out that protected also gives access to the whole package, not only to subclasses, so `Main` could change it directly. I changed it to private. Default access was confusing too, because all my classes are in the same package and it looks the same as public from `Main`.

## Project Structure

```
assignment2-vehicle-system/
├── src/
│   ├── Vehicle.java
│   ├── Car.java
│   ├── ElectricCar.java
│   ├── Motorcycle.java
│   ├── Truck.java
│   ├── Driver.java
│   └── Main.java
├── docs/
│   ├── screenshots/
│   │   ├── program-output-1.png
│   │   └── program-output-2.png
│   └── uml-diagram.png
├── README.md
└── .gitignore
```

## Git Workflow

I worked in separate branches and merged each one into `main`:

- `feature/vehicle` - abstract `Vehicle` and the subclasses
- `feature/driver` - `Driver` class and the link between drivers and vehicles
- `feature/main` - main program and the array
- `feature/docs` - README, UML diagram and screenshot
