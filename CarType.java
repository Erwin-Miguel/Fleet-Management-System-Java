public enum CarType {
    SUV(50),
    SEDAN(40),
    TRUCK(70),
    HATCHBACK(35);

    private double pricePerDay;

    CarType(double pricePerDay) {
        this.pricePerDay = pricePerDay;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }
}
