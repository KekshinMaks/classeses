/**
 * Главный класс для демонстрации работы иерархии транспорта.
 */
public class Main {
    public static void main(String[] args) {
        Car car = new Car(120, "бензине");
        Bicycle bicycle = new Bicycle(25, 7);

        // Демонстрация абстрактного метода (через реализацию)
        car.move();
        bicycle.move();

        // Демонстрация перегрузки метода
        car.drive();
        car.drive("Москва");
    }
}
