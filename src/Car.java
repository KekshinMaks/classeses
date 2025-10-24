/**
 * Класс, представляющий автомобиль — наследник абстрактного класса Transport.
 */
public class Car extends Transport {
    /** Тип топлива автомобиля */
    private String fuelType;

    /**
     * Конструктор класса Car.
     * @param speed скорость автомобиля
     * @param fuelType тип топлива автомобиля
     */
    public Car(int speed, String fuelType) {
        super(speed);
        this.fuelType = fuelType;
    }

    /**
     * Переопределённый метод move() — описывает движение автомобиля.
     */
    @Override
    public void move() {
        System.out.println("Автомобиль движется со скоростью " + getSpeed() + " км/ч на " + fuelType + ".");
    }

    /**
     * Метод drive() — основное действие автомобиля.
     */
    public void drive() {
        System.out.println("Автомобиль на " + fuelType + " начал движение.");
    }

    /**
     * Перегруженный метод drive() с параметром.
     * @param destination место назначения
     */
    public void drive(String destination) {
        System.out.println("Автомобиль едет в направлении: " + destination + ".");
    }

    // --- Getter и Setter ---
    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }
}
