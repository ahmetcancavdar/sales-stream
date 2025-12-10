import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.*;

public class Main {

    public static void main(String[] args) throws IOException {

        // 1. DATA LOADING - CSV dosyasını okuyup List<Sale> oluşturma
        List<Sale> sales = Files.lines(Paths.get("sales-data.csv"))
                .skip(1) // header atla
                .map(Main::parseLineToSale)
                .collect(Collectors.toList());

        System.out.println("\n=== DATA LOADED ===");
        sales.forEach(System.out::println);

        // 2. FILTERING+SORTING (Electronics && amount > 200)
        System.out.println("\n=== ELECTRONICS SALES > 200 (DESCENDING) ===");

        List<Sale> filtered = sales.stream()
                .filter(s -> s.getCategory().equalsIgnoreCase("Electronics"))
                .filter(s -> s.getAmount() > 200)
                .sorted(Comparator.comparingDouble(Sale::getAmount).reversed())
                .collect(Collectors.toList());

        filtered.forEach(System.out::println);


        // 3. SIMPLE AGGREGATION (Total + Average)
        System.out.println("\n=== TOTAL & AVERAGE AMOUNT ===");

        double total = sales.stream()
                .mapToDouble(Sale::getAmount)
                .sum();

        double average = sales.stream()
                .mapToDouble(Sale::getAmount)
                .average()
                .orElse(0);

        System.out.println("Total Revenue: $" + total);
        System.out.println("Average Sale: $" + average);

        // 4. GROUPING BY CITY

        System.out.println("\n=== SALES COUNT BY CITY ===");

        Map<String, Long> salesByCity = sales.stream()
                .collect(Collectors.groupingBy(Sale::getCity, Collectors.counting()));

        salesByCity.forEach((city, count) ->
                System.out.println(city + ": " + count + " transactions"));
        // 5. HIGHEST TRANSACTION PER REGION

        System.out.println("\n=== HIGHEST TRANSACTION PER REGION ===");

        Map<String, Optional<Sale>> highestPerRegion = sales.stream()
                .collect(Collectors.groupingBy(
                        Sale::getRegion,
                        Collectors.maxBy(Comparator.comparingDouble(Sale::getAmount))
                ));

        highestPerRegion.forEach((region, sale) -> {
            System.out.println(region + " REGION BEST SALE: " +
                    sale.orElse(null));
        });
    }

    // CSV Line Parse Helper

    private static Sale parseLineToSale(String line) {
        String[] p = line.split(",");

        return new Sale(
                Integer.parseInt(p[0]),
                p[1],
                p[2],
                p[3],
                Double.parseDouble(p[4]),
                p[5],
                p[6],
                p[7]
        );
    }
}
