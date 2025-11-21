/**
 * Класс, представляющий велосипед — наследник абстрактного класса Transport.
 */
public class Bicycle extends Transport {
    /** Количество передач у велосипеда */
    private int gearCount;

    /**
     * Конструктор класса Bicycle.
     * @param speed скорость велосипеда
     * @param gearCount количество передач
     */
    public Bicycle(int speed, int gearCount) {
        super(speed);
        this.gearCount = gearCount;
    }

    /**
     * Переопределённый метод move() — описывает движение велосипеда.
     */
    @Override
    public void move() {
        System.out.println("Велосипед с " + gearCount + " передачами движется со скоростью " + getSpeed() + " км/ч.");
    }

    /**
     * Реализация метода интерфейса VehicleInfo.
     */
    @Override
    public void showInfo() {
        System.out.println("Велосипед, год: " + DEFAULT_YEAR);
    }

    // --- Getter и Setter ---
    public int getGearCount() {
        return gearCount;
    }

    public void setGearCount(int gearCount) {
        this.gearCount = gearCount;
    }
}