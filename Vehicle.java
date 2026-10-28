public class Vehicle {
    // Attributes are strictly encapsulated (private)
    private String make;
    private String model;
    private int year;

    // Constructor to initialize attributes
    public Vehicle(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    // Accessors (getters) for subclasses to retrieve the data
    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }
}
