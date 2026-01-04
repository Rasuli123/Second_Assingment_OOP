public class Bus extends Vehicle implements Serviceable {
    private int passengerCapacity;

    public Bus(String model, int year, double basePrice, int passengerCapacity) {
        super(model, year, basePrice);
        this.passengerCapacity = passengerCapacity;
    }

    public int getPassengerCapacity() { return passengerCapacity; }

    @Override
    public double calculateInsuranceFee() {
        // formula: basePrice * 0.08 + age * 200
        return getBasePrice() * 0.08 + getAge(2026) * 200;
    }

    @Override
    public void performService() {
        System.out.println("Servicing Bus. Safety inspection, tire change, oil check");
    }

    @Override
    public int getServiceIntervalKm() {
        return 10000;
    }

    @Override
    public String toString() {
        return super.toString() + " | Capacity: " + passengerCapacity + " passengers";
    }
}