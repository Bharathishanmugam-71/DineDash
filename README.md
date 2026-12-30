# DineDash - Restaurant Management

A beginner-friendly Core Java console application that maintains a restaurant directory:
restaurant details, locations, cuisine types and operating hours.
Real-world inspiration: Zomato, Swiggy.

## Features

- Register restaurants
- View and search restaurants (by name, location or cuisine)
- Update restaurant information
- Remove restaurant listings

Data is saved in `restaurant-data.dat` using Java object serialization. The file is created
when you register your first restaurant.

## Files

1. `Restaurant.java` - stores one restaurant's details
2. `DataFile.java` - holds the list of restaurants
3. `FileHandler.java` - loads and saves the data
4. `RestaurantService.java` - register, view, search, update and remove
5. `Main.java` - menu and program start

## Run

```text
javac *.java
java Main
```
