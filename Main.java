import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    private static String readText(String message) {
        while (true) {
            System.out.print(message);
            String text = scanner.nextLine().trim();
            if (!text.isEmpty()) return text;
            System.out.println("This field cannot be empty.");
        }
    }

    private static int readNumber(String message) {
        while (true) {
            try {
                return Integer.parseInt(readText(message));
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static String readTime(String message) {
        while (true) {
            String time = readText(message);
            if (time.matches("([01][0-9]|2[0-3]):[0-5][0-9]")) return time;
            System.out.println("Please use HH:MM, for example 09:00 or 22:30.");
        }
    }

    private static void showMenu() {
        System.out.println("\n=== DINEDASH RESTAURANT MANAGEMENT ===");
        System.out.println("1. View restaurants");
        System.out.println("2. Search restaurants");
        System.out.println("3. Register restaurant");
        System.out.println("4. Update restaurant");
        System.out.println("5. Remove restaurant");
        System.out.println("0. Exit");
    }

    public static void main(String[] args) {
        RestaurantService service = new RestaurantService();
        int choice;

        do {
            showMenu();
            choice = readNumber("Choose an option: ");

            if (choice == 1) {
                service.listRestaurants();
            } else if (choice == 2) {
                service.searchRestaurants(readText("Name, location or cuisine: "));
            } else if (choice == 3) {
                String name = readText("Restaurant name: ");
                String location = readText("Location: ");
                String cuisine = readText("Cuisine type: ");
                String opening = readTime("Opening time (HH:MM): ");
                String closing = readTime("Closing time (HH:MM): ");
                String phone = readText("Phone: ");
                service.addRestaurant(name, location, cuisine, opening, closing, phone);
            } else if (choice == 4) {
                int id = readNumber("Restaurant ID to update: ");
                if (service.findRestaurant(id) == null) {
                    System.out.println("Restaurant not found.");
                    continue;
                }
                String name = readText("New name: ");
                String location = readText("New location: ");
                String cuisine = readText("New cuisine type: ");
                String opening = readTime("New opening time (HH:MM): ");
                String closing = readTime("New closing time (HH:MM): ");
                String phone = readText("New phone: ");
                service.updateRestaurant(id, name, location, cuisine, opening, closing, phone);
            } else if (choice == 5) {
                service.removeRestaurant(readNumber("Restaurant ID to remove: "));
            } else if (choice == 0) {
                System.out.println("Goodbye!");
            } else {
                System.out.println("Please choose an option from the menu.");
            }
        } while (choice != 0);

        scanner.close();
    }
}
