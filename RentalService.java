import java.util.ArrayList;
import java.io.*;

public class RentalService {

    private ArrayList<Car> cars;
    private ArrayList<Customer> customers;

    public RentalService() {
        cars = new ArrayList<>();
        customers = new ArrayList<>();
    }

    public void addCar(Car car) {
        cars.add(car);
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void rentCar(Customer customer, Car car, int days) {
        if (car.isAvailable()) {
            car.rent();
            Rental rental = new Rental(customer, car, days);
            customer.addRental(rental);

            saveCarsToFile();
            saveRentalToFile(rental);

            System.out.println("Rental successful: " +
                    rental.getTotalRentalPrice() + " €");
        } else {
            System.out.println("Car not available.");
        }
    }

    public void displayAvailableCars() {
        System.out.println("Available cars:");
        for (Car c : cars) {
            if (c.isAvailable()) {
                System.out.println(c.getDetails());
            }
        }
    }

    /* ---------- FILES ---------- */

    public void saveCarsToFile() {
        try {
            FileWriter writer = new FileWriter("cars.txt");
            for (Car c : cars) {
                writer.write(
                    c.getLicensePlate() + "," +
                    c.getType() + "," +
                    c.isAvailable() + "\n"
                );
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Error writing cars file");
        }
    }

    public void loadCarsFromFile() {
        try {
            File file = new File("cars.txt");
            if (!file.exists()) return;

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            cars.clear();

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                Car car = new Car(parts[0], CarType.valueOf(parts[1]));
                car.setAvailable(Boolean.parseBoolean(parts[2]));
                cars.add(car);
            }
            reader.close();
        } catch (Exception e) {
            System.out.println("Error loading cars file");
        }
    }

    public void saveCustomersToFile() {
        try {
            FileWriter writer = new FileWriter("customers.txt");
            for (Customer c : customers) {
                writer.write(
                    c.getName() + "," +
                    c.getDriverLicense() + "," +
                    c.getEmail() + "\n"
                );
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Error writing customers file");
        }
    }

    public void loadCustomersFromFile() {
        try {
            File file = new File("customers.txt");
            if (!file.exists()) return;

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            customers.clear();

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                customers.add(new Customer(parts[0], parts[1], parts[2]));
            }
            reader.close();
        } catch (Exception e) {
            System.out.println("Error loading customers file");
        }
    }

    public void saveRentalToFile(Rental rental) {
        try {
            FileWriter writer = new FileWriter("rentals.txt", true);
            writer.write(
                rental.getCustomer().getName() + "," +
                rental.getCar().getLicensePlate() + "," +
                rental.getRentalDays() + "," +
                rental.getTotalRentalPrice() + "\n"
            );
            writer.close();
        } catch (IOException e) {
            System.out.println("Error writing rentals file");
        }
    }
}
