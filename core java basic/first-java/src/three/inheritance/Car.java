package three.inheritance;

public class Car extends Vechicle{
    private int doors;
    public Car(String brand, int speed, int doors) {
       super(brand, speed);
        this.doors = doors;
//        this.speed = speed;
//        this.doors = doors;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Brand: " + getBrand() + ", Speed: " + getSpeed() + " hm/hr " + doors + " doors");
    }
}