public class Insurance {
    private final String name;
    private double pricePerDay;
    public Insurance(String name, double pricePerDay) {
        this.name = name;
        setPricePerDay(pricePerDay);
    }
    public String getName() {
        return name;
    }
    public double getPricePerDay() {
        return pricePerDay;
    }
    public void setPricePerDay(double pricePerDay) {
        if (pricePerDay < 0) {
            throw new IllegalArgumentException("Стоимость страховки не может быть отрицательной");
        }
        this.pricePerDay = pricePerDay;
    }
}
