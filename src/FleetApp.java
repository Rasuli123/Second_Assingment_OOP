import java.util.*;

public class FleetApp {
    private List<Vehicle> vehicles = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> printAllVehicles();
                case 2 -> addCar();
                case 3 -> addBus();
                case 4 -> showTotalInsuranceFees();
                case 5 -> showVehiclesOlderThan();
                case 6 -> performServiceForAll();
                case 7 -> {
                    System.out.println("Goodbye! Exiting Fleet Management System.");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n=== Fleet Management App ===");
        System.out.println("1. Print all vehicles");
        System.out.println("2. Add new car");
        System.out.println("3. Add new bus");
        System.out.println("4. Show total yearly insurance fees");
        System.out.println("5. Show vehicles older than given years");
        System.out.println("6. Perform service for all vehicles");
        System.out.println("7. Quit");
    }

    private void printAllVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles in the fleet.");
        } else {
            vehicles.forEach(System.out::println);
        }
    }

    private void addCar() {
        String model = readString("Enter model: ");
        int year = readInt("Enter year: ");
        double price = readDouble("Enter base price: ");
        int doors = readInt("Enter number of doors: ");
        vehicles.add(new Car(model, year, price, doors));
        System.out.println("Car added successfully!");
    }

    private void addBus() {
        String model = readString("Enter model: ");
        int year = readInt("Enter year: ");
        double price = readDouble("Enter base price: ");
        int capacity = readInt("Enter passenger capacity: ");
        vehicles.add(new Bus(model, year, price, capacity));
        System.out.println("Bus added successfully!");
    }

    private void showTotalInsuranceFees() {
        double total = vehicles.stream()
                .mapToDouble(Vehicle::calculateInsuranceFee)
                .sum();
        System.out.printf("Total yearly insurance fees: %.2f%n", total);
    }

    private void showVehiclesOlderThan() {
        int currentYear = readInt("Enter current year: ");
        int n = readInt("Enter minimum age: ");
        vehicles.stream()
                .filter(v -> v.getAge(currentYear) > n)
                .forEach(System.out::println);
    }

    private void performServiceForAll() {
        for (Vehicle v : vehicles) {
            if (v instanceof Serviceable s) {
                s.performService();
            }
        }
    }

    private String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private int readInt(String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(scanner.nextLine());
    }

    private double readDouble(String prompt) {
        System.out.print(prompt);
        return Double.parseDouble(scanner.nextLine());
    }

    public static void main(String[] args) { new FleetApp().run();
    }
}