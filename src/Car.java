/**
 * Класс, представляющий автомобиль — наследник абстрактного класса Transport.
 */
public class Car extends Transport {
    /** Тип топлива автомобиля (enum) */
    private FuelTypeEnum fuelType;

    /**
     * Конструктор класса Car.
     * @param speed скорость автомобиля
     * @param fuelType тип топлива автомобиля (enum)
     */
    public Car(int speed, FuelTypeEnum fuelType) {
        super(speed);
        this.fuelType = fuelType;
    }

    /**
     * Переопределённый метод move() — описывает движение автомобиля.
     */
    @Override
    public void move() {
        System.out.println("Автомобиль движется со скоростью " + getSpeed() +
                " км/ч на топливе: " + fuelType + ".");
    }

    /**
     * Реализация метода showInfo() из интерфейса.
     */
    @Override
    public void showInfo() {
        System.out.println("Автомобиль (" + fuelType + "), год: " + DEFAULT_YEAR);
    }

    /**
     * Метод drive() — основное действие автомобиля.
     */
    public void drive() {
        System.out.println("Автомобиль начал движение.");
    }

    /**
     * Перегруженный метод drive() с параметром.
     * @param destination место назначения
     */
    public void drive(String destination) {
        System.out.println("Автомобиль едет в направлении: " + destination + ".");
    }

    // --- Getter и Setter ---
    public FuelTypeEnum getFuelType() {
        return fuelType;
    }

    public void setFuelType(FuelTypeEnum fuelType) {
        this.fuelType = fuelType;
    }
}
