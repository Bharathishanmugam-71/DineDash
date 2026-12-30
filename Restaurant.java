import java.io.Serializable;

public class Restaurant implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private String location;
    private String cuisine;
    private String openingTime;
    private String closingTime;
    private String phone;

    public Restaurant(int id, String name, String location, String cuisine,
                      String openingTime, String closingTime, String phone) {
        this.id = id;
        update(name, location, cuisine, openingTime, closingTime, phone);
    }

    public void update(String name, String location, String cuisine,
                       String openingTime, String closingTime, String phone) {
        this.name = name;
        this.location = location;
        this.cuisine = cuisine;
        this.openingTime = openingTime;
        this.closingTime = closingTime;
        this.phone = phone;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getCuisine() {
        return cuisine;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + location + " | " + cuisine
                + " | " + openingTime + "-" + closingTime + " | " + phone;
    }
}
