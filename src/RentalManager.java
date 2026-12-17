public class RentalManager {
    private static int totalOrdersCount = 0;
    private static double totalRevenue = 0;
    public static void processRental(Car car, int days, double finalPrice) {
        totalRevenue += finalPrice;
        totalOrdersCount++;
        System.out.println("Аренда оплачена. Машина: " + car.getModel()
                + "\nТариф: " + car.getTariff()
                + " | Дней: " + days
                + " | К оплате: " + finalPrice + " руб.");
        if (car.getAppliedInsurance() != null) {
            System.out.println("- - - Страховка: " + car.getAppliedInsurance().getName()
                    + " (" + car.getAppliedInsurance().getPricePerDay() + " рублей в день)");
        }
    }
    public static int getTotalOrdersCount() {
        return totalOrdersCount;
    }
    public static double getTotalRevenue() {
        return totalRevenue;
    }
    public static void printGlobalStats() {
        System.out.println("\n-------");
        System.out.println("ПОЛНАЯ СТАТИСТИКА ДОХОДОВ ОТ АРЕНДЫ АВТО");
        System.out.println("-------");
        System.out.println("Всего аренд: " + totalOrdersCount);
        System.out.println("Общая выручка: " + totalRevenue + " руб.");
        System.out.println("-------");
    }
    public static void main(String[] args) {
        System.out.println("-- Меню аренды --\n");
        Insurance kasko = new Insurance("КАСКО", 1000);

        Car car1 = new Car("lada vesta", 2000);
        processRental(car1, 3, car1.calculateCost(3));
        System.out.println();

        Car car2 = new Car("kia k5", 2500, "COMFORT");
        System.out.println("Цена за день со страховкой: " + car2.calculateCost(kasko) + " руб.");
        processRental(car2, 5, car2.calculateCost(5, 10));
        System.out.println();

        Car car3 = new Car("mercedes maybach s class 2026", 30000, "BUSINESS");
        System.out.println("Цена за день: " + car3.calculateCost() + " руб.");
        processRental(car3, 2, car3.calculateCost(2));
        printGlobalStats();
    }
}