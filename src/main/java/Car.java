public class Car {
    private final String name;
    private final int speed;

    public Car(String name, int speed) {
        this.name = name;
        this.speed = speed;
    }

    public int calculateDistance(int hours) {
        return hours * speed;
    }

    public String getName() {
        return this.name;
    }
}
