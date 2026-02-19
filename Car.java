public class Car {

    private String licensePlate;
    private CarType type;
    private boolean available;

    public Car(String licensePlate, CarType type) {
        this.licensePlate = licensePlate;
        this.type = type;
        this.available = true;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public CarType getType() {
        return type;
    }

    public boolean isAvailable() {
        return available;
    }

    public void rent() {
        available = false;
    }

    public void returnCar() {
        available = true;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public String getDetails() {
        return "Car [plate = " + licensePlate +
               ", type = " + type +
               ", price/day = " + type.getPricePerDay() +
               ", available = " + available + "]";
    }
}
