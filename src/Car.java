public class Car {
    private static final double ECONOMY_COEFFICIENT = 1.0;
    private static final double COMFORT_COEFFICIENT = 1.4;
    private static final double BUSINESS_COEFFICIENT = 2.2;
    private static final String DEFAULT_TARIFF = "ECONOMY";
    private final String model;
    private final double baseDailyPrice;
    private final String tariff;
    private Insurance appliedInsurance = null;
    public Car(String model, double baseDailyPrice) {
        this(model, baseDailyPrice, DEFAULT_TARIFF);
    }
    public Car(String model, double baseDailyPrice, String tariff) {
        if (baseDailyPrice < 0) {
            throw new IllegalArgumentException("Цена не может быть отрицательной");
        }
        this.model = model;
        this.baseDailyPrice = baseDailyPrice;
        this.tariff = tariff.toUpperCase();
    }
    public double calculateCost() {
        double coefficient = switch (tariff) {
            case "ECONOMY" -> ECONOMY_COEFFICIENT;
            case "COMFORT" -> COMFORT_COEFFICIENT;
            case "BUSINESS" -> BUSINESS_COEFFICIENT;
            default -> throw new IllegalArgumentException("Неизвестный тариф: " + tariff);
        };
        return round(baseDailyPrice * coefficient);
    }
    public double calculateCost(Insurance insurance) {
        if (insurance == null) {
            throw new IllegalArgumentException("Страховка не задана");
        }
        this.appliedInsurance = insurance;
        return getDailyTotal();
    }
    public double calculateCost(int days) {
        if (days <= 0) {
            throw new IllegalArgumentException("Количество дней должно быть больше нуля");
        }
        return round(getDailyTotal() * days);
    }
    public double calculateCost(int days, double discount) {
        if (discount < 0 || discount > 100) {
            throw new IllegalArgumentException("Скидка должна быть от 0 до 100%");
        }
        double totalWithoutDiscount = calculateCost(days);
        return round(totalWithoutDiscount * (1.0 - discount / 100));
    }
    private double getDailyTotal() {
        double daily = calculateCost();
        if (appliedInsurance != null) {
            daily += appliedInsurance.getPricePerDay();
        }
        return round(daily);
    }
    private static double round(double value) {
        return Math.round(value * 100) / 100;
    }
    public String getModel() {
        return model;
    }
    public double getBaseDailyPrice() {
        return baseDailyPrice;
    }
    public String getTariff() {
        return tariff;
    }
    public Insurance getAppliedInsurance() {
        return appliedInsurance;
    }
}
