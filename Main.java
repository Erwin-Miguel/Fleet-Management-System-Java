import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        RentalService service = new RentalService();
        Scanner sc = new Scanner(System.in);

        service.loadCarsFromFile();
        service.loadCustomersFromFile();

        /* ---------- CUSTOMER ---------- */
        System.out.println("=== Customer information ===");
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your driver license: ");
        String license = sc.nextLine();

        System.out.print("Enter your email: ");
        String email = sc.nextLine();

        Customer customer = new Customer(name, license, email);
        service.addCustomer(customer);
        service.saveCustomersToFile();

        /* ---------- CAR ---------- */
        System.out.println("\n=== Car information ===");
        System.out.print("Enter license plate: ");
        String plate = sc.nextLine();

        System.out.println("Choose car type:");
        System.out.println("1 - SUV");
        System.out.println("2 - SEDAN");
        System.out.println("3 - TRUCK");
        System.out.println("4 - HATCHBACK");

        int choice = sc.nextInt();
        sc.nextLine(); // vider le buffer

        CarType type;
        switch (choice) {
            case 1: type = CarType.SUV; break;
            case 2: type = CarType.SEDAN; break;
            case 3: type = CarType.TRUCK; break;
            case 4: type = CarType.HATCHBACK; break;
            default:
                System.out.println("Invalid choice, default SUV");
                type = CarType.SUV;
        }

        Car car = new Car(plate, type);
        service.addCar(car);
        service.saveCarsToFile();

        /* ---------- RENTAL ---------- */
        System.out.print("\nEnter number of rental days: ");
        int days = sc.nextInt();

        service.rentCar(customer, car, days);

        System.out.println("\nThank you! Data saved successfully.");

        sc.close();
    }
}
