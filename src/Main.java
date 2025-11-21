public class Main {
    public static void main(String[] args) {
        Car car = new Car(120, FuelTypeEnum.GASOLINE);
        Bicycle bicycle = new Bicycle(25, 7);

        car.move();
        bicycle.move();

        car.drive();
        car.drive("Москва");

        car.showInfo();
        bicycle.showInfo();
    }
}