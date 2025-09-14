package app;

// Main.java
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
                new Product("Laptop", "Electronics", 1200.0),
                new Product("Coffee Maker", "Appliances", 80.0),
                new Product("Headphones", "Electronics", 150.0),
                new Product("Blender", "Appliances", 50.0)
        );

        Map<String, Double> result = products.stream()
                .collect(Collectors.groupingBy(Product::getCategory, Collectors.averagingDouble(Product::getPrice)));

        System.out.println("Результат: " + result);

        Map<String, List<Product>> byCategory = products.stream()
                .collect(Collectors.groupingBy(Product::getCategory));

        byCategory.forEach((cat, list) -> {
            System.out.println("Category: " + cat + " -> " + list);
        });

        System.out.println();

        Map<String, Double> avgPriceByCategory = products.stream()
                .collect(Collectors.groupingBy(
                        Product::getCategory,
                        Collectors.averagingDouble(Product::getPrice)
                ));

        System.out.println("Average price by category:");
        avgPriceByCategory.forEach((cat, avg) ->
                System.out.println(cat + " -> " + String.format(Locale.US, "%.2f", avg)));

        System.out.println();

        Optional<Map.Entry<String, Double>> maxAvgEntry = avgPriceByCategory.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue());

        maxAvgEntry.ifPresent(entry ->
                System.out.println("Category with highest average price: " +
                        entry.getKey() + " (avg = " +
                        String.format(Locale.US, "%.2f", entry.getValue()) + ")"));

    }
}
