import java.io.Serializable;
import java.util.ArrayList;

public class DataFile implements Serializable {
    private static final long serialVersionUID = 1L;

    private ArrayList<Restaurant> restaurants = new ArrayList<>();

    public ArrayList<Restaurant> getRestaurants() {
        return restaurants;
    }
}
