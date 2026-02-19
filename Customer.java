import java.util.ArrayList;

public class Customer {

    private String name;
    private String driverLicense;
    private String email;
    private ArrayList<Rental> rentals;

    public Customer(String name, String driverLicense, String email) {
        this.name = name;
        this.driverLicense = driverLicense;
        this.email = email;
        this.rentals = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getDriverLicense() {
        return driverLicense;
    }

    public String getEmail() {
        return email;
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }
}
