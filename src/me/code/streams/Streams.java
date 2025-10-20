package me.code.streams;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Exempel på hur Streams fungerar i Java!
 *
 * Streams är ett sätt att bearbeta samlingar av data (listor, set, etc.)
 * på ett smidigt och läsbart sätt. Man kan filtrera, transformera, sortera
 * och göra massa annat coolt med sina listor!
 *
 * Tänk på streams som en "pipeline" där data flödar igenom olika steg.
 */
public class Streams {

    /**
     * Exempel 1: Grundläggande stream-operationer
     * Här visar vi filter, map, skip och limit
     */
    public static void basicStreamExample() {
        System.out.println("=== GRUNDLÄGGANDE STREAM EXEMPEL ===\n");

        // Skapar en lista med maträtter
        ArrayList<String> foods = new ArrayList<>();
        foods.add("Tacos");
        foods.add("Pancakes");
        foods.add("Hamburgers");
        foods.add("Pasta");
        foods.add("Rice");

        System.out.println("Alla maträtter: " + foods);

        // Stream-exempel: Filter, map och transformera
        List<Integer> lengthsDoubled = foods.stream()
                .filter((food) -> food.length() <= 5)    // Behåll bara korta namn (5 bokstäver eller mindre)
                .map((food) -> food.length())            // Omvandla varje matnamn till dess längd
                .map((length) -> length * 2)             // Dubbla längden
                .toList();                               // Samla ihop allt till en ny lista

        System.out.println("\nMaträtter med korta namn (längd * 2): " + lengthsDoubled);

        // Exempel på SKIP och LIMIT - super användbart för paginering!
        // Skip = hoppa över X element
        // Limit = ta bara X element

        // Exempel: Vi vill ha sida 1 (första 3 maträtterna)
        List<String> page1 = foods.stream()
                .skip(0)   // Hoppa över 0 (börja från början)
                .limit(3)  // Ta bara 3 stycken
                .toList();
        System.out.println("\nSida 1 (0-3): " + page1);

        // Exempel: Vi vill ha sida 2 (nästa 3 maträtter)
        List<String> page2 = foods.stream()
                .skip(3)   // Hoppa över de första 3
                .limit(3)  // Ta de nästa 3
                .toList();
        System.out.println("Sida 2 (3-6): " + page2);

        // forEach är ett annat sätt att loopa igenom resultat
        System.out.println("\nAlla maträtter med forEach:");
        foods.stream()
                .forEach((food) -> System.out.println("- " + food));
    }

    /**
     * Exempel 2: Jobba med User-objekt
     * Här visar vi hur man kan filtrera och transformera objekt
     */
    public static void userExample() {
        System.out.println("\n=== USER EXEMPEL ===\n");

        ArrayList<User> users = User.createUsers();

        System.out.println("Antal användare totalt: " + users.size());

        // Exempel 1: Hämta email-adresser för alla AKTIVA användare
        System.out.println("\nEmail till aktiva användare:");
        users.stream()
                .filter(user -> user.isActive())    // Filtrera: behåll bara aktiva users
                .map(user -> user.getEmail())       // Transformera: plocka ut emailen
                .forEach(email -> {
                    System.out.println("- " + email);
                });

        // Exempel 2: Plocka ut alla förnamn
        System.out.println("\nAlla förnamn:");
        users.stream()
                .map(user -> {
                    // Dela upp "Alice Johnson" till ["Alice", "Johnson"]
                    String[] split = user.getName().split(" ");
                    return split[0];  // Returnera förnamnet (index 0)
                })
                .forEach(firstName -> {
                    System.out.println("- " + firstName);
                });

        // Exempel 3: Räkna aktiva vs inaktiva användare
        long activeCount = users.stream()
                .filter(user -> user.isActive())
                .count();

        long inactiveCount = users.stream()
                .filter(user -> !user.isActive())
                .count();

        System.out.println("\nStatistik:");
        System.out.println("Aktiva användare: " + activeCount);
        System.out.println("Inaktiva användare: " + inactiveCount);
    }

    /**
     * Exempel 3: Jobba med Product-objekt
     * Här visar vi mer avancerade operationer som filtrering på flera villkor och sortering
     */
    public static void productExample() {
        System.out.println("\n=== PRODUKT EXEMPEL ===\n");

        ArrayList<Product> products = Product.createProducts();

        // Exempel 1: Hitta alla billiga produkter (under 10kr)
        System.out.println("Produkter under 10kr:");
        products.stream()
                .filter((product) -> product.getPrice() < 10.0)   // Filtrera på pris
                .map((product) -> product.getName())              // Plocka ut namnet
                .forEach((productName) -> {
                    System.out.println("- " + productName);
                });

        // Exempel 2: Hitta mat och snacks, sortera på pris, visa de 5 billigaste
        System.out.println("\nDe 5 billigaste mat/snacks-produkterna:");
        products.stream()
                // Filtrera: behåll bara SNACKS eller FOOD
                .filter((product) ->
                    product.getCategory() == Product.Category.SNACKS ||
                    product.getCategory() == Product.Category.FOOD
                )
                // Sortera: billigaste först
                // Comparator.comparingDouble är ett smidigare sätt än manuell if-else!
                .sorted(Comparator.comparingDouble(Product::getPrice))
                // Ta bara de 5 första
                .limit(5)
                // Skriv ut resultatet
                .forEach((product) -> {
                    System.out.println("- " + product.getName() +
                            " (" + product.getPrice() + "kr)");
                });

        // Exempel 3: Räkna ut totalpris för alla produkter på rea
        System.out.println("\nProdukter på rea:");
        double totalSaleValue = products.stream()
                .filter(Product::isSale)  // Behåll bara produkter på rea
                .peek(product -> System.out.println("- " + product.getName() +
                        " (" + product.getPrice() + "kr)"))  // peek = "kika på" varje element utan att ändra det
                .mapToDouble(Product::getPrice)  // Omvandla till Double-stream för summering
                .sum();  // Summera alla priser

        System.out.println("\nTotalt värde på alla rea-produkter: " + totalSaleValue + "kr");

        // Exempel 4: Gruppera produkter per kategori och räkna hur många det finns
        System.out.println("\nAntal produkter per kategori:");
        for (Product.Category category : Product.Category.values()) {
            long count = products.stream()
                    .filter(product -> product.getCategory() == category)
                    .count();
            System.out.println("- " + category + ": " + count + " st");
        }
    }

    /**
     * Kör alla stream-exempel i ordning
     */
    public static void runAll() {
        basicStreamExample();
        userExample();
        productExample();
    }
}
