/**
 * Абстрактный класс, представляющий транспортное средство.
 */
public abstract class Transport implements VehicleInfo {
    /** Скорость транспортного средства (в км/ч) */
    private int speed;

    /**
     * Конструктор класса Transport.
     * @param speed скорость транспортного средства
     */
    public Transport(int speed) {
        this.speed = speed;
    }

    /**
     * Абстрактный метод, который должен быть реализован в дочерних классах.
     */
    public abstract void move();

    // --- Getter и Setter ---
    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }
}