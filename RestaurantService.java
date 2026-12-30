import java.util.ArrayList;

public class RestaurantService {
    private DataFile data;
    private int nextId = 1;

    public RestaurantService() {
        data = FileHandler.loadData();
        for (Restaurant restaurant : data.getRestaurants()) {
            if (restaurant.getId() >= nextId) nextId = restaurant.getId() + 1;
        }
    }

    public Restaurant findRestaurant(int id) {
        for (Restaurant restaurant : data.getRestaurants()) {
            if (restaurant.getId() == id) return restaurant;
        }
        return null;
    }

    public void listRestaurants() {
        if (data.getRestaurants().isEmpty()) {
            System.out.println("No restaurants found.");
            return;
        }
        for (Restaurant restaurant : data.getRestaurants()) System.out.println(restaurant);
    }

    // Matches part of the name, location or cuisine, ignoring upper/lower case.
    public void searchRestaurants(String keyword) {
        String word = keyword.toLowerCase();
        ArrayList<Restaurant> matches = new ArrayList<>();
        for (Restaurant restaurant : data.getRestaurants()) {
            if (restaurant.getName().toLowerCase().contains(word)
                    || restaurant.getLocation().toLowerCase().contains(word)
                    || restaurant.getCuisine().toLowerCase().contains(word)) {
                matches.add(restaurant);
            }
        }
        if (matches.isEmpty()) {
            System.out.println("No matching restaurants.");
            return;
        }
        for (Restaurant restaurant : matches) System.out.println(restaurant);
    }

    public void addRestaurant(String name, String location, String cuisine,
                              String openingTime, String closingTime, String phone) {
        data.getRestaurants().add(new Restaurant(nextId++, name, location, cuisine,
                openingTime, closingTime, phone));
        FileHandler.saveData(data);
        System.out.println("Restaurant registered.");
    }

    public void updateRestaurant(int id, String name, String location, String cuisine,
                                 String openingTime, String closingTime, String phone) {
        Restaurant restaurant = findRestaurant(id);
        if (restaurant == null) {
            System.out.println("Restaurant not found.");
            return;
        }
        restaurant.update(name, location, cuisine, openingTime, closingTime, phone);
        FileHandler.saveData(data);
        System.out.println("Restaurant updated.");
    }

    public void removeRestaurant(int id) {
        Restaurant restaurant = findRestaurant(id);
        if (restaurant == null) {
            System.out.println("Restaurant not found.");
            return;
        }
        data.getRestaurants().remove(restaurant);
        FileHandler.saveData(data);
        System.out.println("Restaurant removed.");
    }
}
