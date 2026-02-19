public class Rental {

    private Customer customer;
    private Car car;
    private int rentalDays;
    private double totalRentalPrice;

    public Rental(Customer customer, Car car, int rentalDays) {
        this.customer = customer;
        this.car = car;
        this.rentalDays = rentalDays;
        this.totalRentalPrice = car.getType().getPricePerDay() * rentalDays;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Car getCar() {
        return car;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public double getTotalRentalPrice() {
        return totalRentalPrice;
    }
}
