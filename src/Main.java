public class Main {
    private String direction;
    private int routeNumber;
    private double totalCost;
    private double totalDistance;
    private boolean hasAirConditioning;

    // Статическое поле для подсчета количества маршрутов
    private static int totalRoutes = 0;

    public Main(String direction, int routeNumber, double totalCost, double totalDistance, boolean hasAirConditioning) {
        this.direction = direction;
        this.routeNumber = routeNumber;
        setTotalCost(totalCost); // Проверка значения стоимости
        setTotalDistance(totalDistance); // Проверка значения расстояния
        this.hasAirConditioning = hasAirConditioning;
        totalRoutes++; // Увеличиваем количество маршрутов
    }

    public Main(String direction, int routeNumber, double totalCost, double totalDistance) {
        this(direction, routeNumber, totalCost, totalDistance, false);
    }

    public Main(String direction, int routeNumber) {
        this(direction, routeNumber, 0, 0, false);
    }

    public String getDirection() {
        return direction;
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }

    public int getRouteNumber() {
        return routeNumber;
    }

    public void setRouteNumber(int routeNumber) {
        this.routeNumber = routeNumber;
    }

    public double getTotalCost() {
        return totalCost;
    }

    // Проверка: Стоимость не может быть отрицательной
    public void setTotalCost(double totalCost) {
        if (totalCost >= 0) {
            this.totalCost = totalCost;
        } else {
            this.totalCost = 0;
        }
    }

    public double getTotalDistance() {
        return totalDistance;
    }

    // Проверка: Расстояние не может быть отрицательным
    public void setTotalDistance(double totalDistance) {
        if (totalDistance >= 0) {
            this.totalDistance = totalDistance;
        } else {
            this.totalDistance = 0;
        }
    }

    public boolean isHasAirConditioning() {
        return hasAirConditioning;
    }

    public void setHasAirConditioning(boolean hasAirConditioning) {
        this.hasAirConditioning = hasAirConditioning;
    }

    public double calculateCostPerKm() {
        if (totalDistance == 0) {
            return 0;
        }
        return totalCost / totalDistance;
    }

    public void printRouteInfo() {
        System.out.println("Направление: " + direction);
        System.out.println("Номер рейса: " + routeNumber);
        System.out.println("Общая стоимость поездки: " + totalCost);
        System.out.println("Общее расстояние: " + totalDistance);
        System.out.println("Наличие кондиционера: " + (hasAirConditioning ? "Да" : "Нет"));
        System.out.println("Стоимость проезда за 1 км: " + calculateCostPerKm() + "\n");
    }

    // Статический метод для получения количества маршрутов
    public static int getTotalRoutes() {
        return totalRoutes;
    }

    public static void main(String[] args) {
        Main route1 = new Main("Москва - Санкт-Петербург", 101, 1500, 700, true);
        Main route2 = new Main("Казань - Уфа", 202, 1000, 500);

        route1.printRouteInfo();
        route2.printRouteInfo();

        System.out.println("Общее количество маршрутов: " + Main.getTotalRoutes());
    }
}
