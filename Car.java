public class Car extends Vehicle {
    private int numberOfDoors;

    public Car(String make, String model, int year, int numberOfDoors) {
        super(make, model, year);
        this.numberOfDoors = numberOfDoors;
    }
    public void  displayCarInfo() {
        System.out.println("Car Make: " + getMake());
        System.out.println("Car Model: " + getModel());
        System.out.println("Car Year: " + getYear());
        System.out.println("Number of Doors: " + numberOfDoors);
    }
}
