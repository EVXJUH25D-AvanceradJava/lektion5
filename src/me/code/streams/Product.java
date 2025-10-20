package me.code.streams;

import java.util.ArrayList;

public class Product {

    private final String name;
    private final Category category;
    private final double price;
    private final boolean sale;

    public Product(String name, Category category, double price, boolean sale) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.sale = sale;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public Category getCategory() {
        return category;
    }

    public boolean isSale() {
        return sale;
    }

    public enum Category {
        SNACKS,
        UTILITY,
        SPORTS,
        FOOD
    }

    public static ArrayList<Product> createProducts() {
        ArrayList<Product> products = new ArrayList<>();

        // SNACKS
        products.add(new Product("Potato Chips", Product.Category.SNACKS, 3.99, true));
        products.add(new Product("Chocolate Bar", Product.Category.SNACKS, 2.49, false));
        products.add(new Product("Pretzels", Product.Category.SNACKS, 4.29, false));
        products.add(new Product("Cookies", Product.Category.SNACKS, 5.99, true));
        products.add(new Product("Popcorn", Product.Category.SNACKS, 3.49, false));
        products.add(new Product("Candy Mix", Product.Category.SNACKS, 6.99, true));
        products.add(new Product("Granola Bars", Product.Category.SNACKS, 7.49, false));

        // UTILITY
        products.add(new Product("Dish Soap", Product.Category.UTILITY, 4.99, false));
        products.add(new Product("Paper Towels", Product.Category.UTILITY, 12.99, true));
        products.add(new Product("Laundry Detergent", Product.Category.UTILITY, 15.49, false));
        products.add(new Product("Trash Bags", Product.Category.UTILITY, 8.99, true));
        products.add(new Product("Hand Sanitizer", Product.Category.UTILITY, 3.29, false));
        products.add(new Product("Sponges", Product.Category.UTILITY, 5.49, false));
        products.add(new Product("Cleaning Spray", Product.Category.UTILITY, 6.79, true));
        products.add(new Product("Light Bulbs", Product.Category.UTILITY, 9.99, false));

        // SPORTS
        products.add(new Product("Basketball", Product.Category.SPORTS, 24.99, true));
        products.add(new Product("Yoga Mat", Product.Category.SPORTS, 29.99, false));
        products.add(new Product("Tennis Racket", Product.Category.SPORTS, 89.99, true));
        products.add(new Product("Soccer Ball", Product.Category.SPORTS, 19.99, false));
        products.add(new Product("Dumbbells Set", Product.Category.SPORTS, 45.99, false));
        products.add(new Product("Jump Rope", Product.Category.SPORTS, 12.49, true));
        products.add(new Product("Water Bottle", Product.Category.SPORTS, 14.99, false));
        products.add(new Product("Resistance Bands", Product.Category.SPORTS, 18.99, true));

        // FOOD
        products.add(new Product("Pasta", Product.Category.FOOD, 2.99, false));
        products.add(new Product("Olive Oil", Product.Category.FOOD, 11.99, true));
        products.add(new Product("Rice", Product.Category.FOOD, 8.49, false));
        products.add(new Product("Canned Tomatoes", Product.Category.FOOD, 3.29, false));
        products.add(new Product("Chicken Breast", Product.Category.FOOD, 9.99, true));
        products.add(new Product("Fresh Salmon", Product.Category.FOOD, 16.99, false));
        products.add(new Product("Frozen Pizza", Product.Category.FOOD, 7.99, true));

        return products;
    }
}
