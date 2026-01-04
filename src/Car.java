public class Car extends Vehicle implements Serviceable {
    private int numberOfDoors;

    public Car(String model, int year, double basePrice, int numberOfDoors) {
        super(model, year, basePrice);
        this.numberOfDoors = numberOfDoors;
    }

    public int getNumberOfDoors() { return numberOfDoors; }

    @Override
    public double calculateInsuranceFee() {
        //formula: basePrice * 0.05 + age * 100
        return getBasePrice() * 0.05 + getAge(2026) * 100;
    }

    @Override
    public void performService() {
        System.out.println("Servicing Car: Oil change, tire rotation, and brake check.");
    }

    @Override
    public int getServiceIntervalKm() {
        return 15000; // Cars serviced every 15,000 km
    }

    @Override
    public String toString() {
        return super.toString() + " | Doors: " + numberOfDoors;
    }
}