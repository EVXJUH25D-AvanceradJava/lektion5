package me.code;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * Exempel på hur Lambdas fungerar i Java!
 *
 * Lambdas är ett sätt att skriva korta funktioner utan att behöva skapa
 * en hel klass eller metod. Man kan tänka på dem som "funktioner på språng".
 */
public class Lambdas {

    /**
     * Exempel 1: Grundläggande lambda-användning
     * Här visar vi hur man kan filtrera listor med lambdas och streams
     */
    public static void basicLambdaExample() {
        // Skapar en lista med länder
        ArrayList<String> countries = new ArrayList<>();
        countries.add("Sweden");
        countries.add("Norway");
        countries.add("Spain");
        countries.add("France");

        System.out.println("=== GRUNDLÄGGANDE LAMBDA EXEMPEL ===\n");
        System.out.println("Alla länder: " + countries);

        // Det gamla, krångliga sättet att filtrera en lista
        // Problem: Vi måste manuellt hålla koll på index och ta bort element
        // Detta är farligt eftersom listan ändrar storlek medan vi loopar!
        ArrayList<String> countriesCopy = new ArrayList<>(countries);
        for (int i = 0; i < countriesCopy.size(); i++) {
            String country = countriesCopy.get(i);
            if (!country.toLowerCase().contains("s")) {
                countriesCopy.remove(i);
                i--; // Måste backa index eftersom listan krymper!
            }
        }
        System.out.println("Länder med 's' (gamla sättet): " + countriesCopy);

        // Det nya, smarta sättet med streams och lambdas!
        // Mycket enklare att läsa och förstå vad som händer
        List<String> filtered = countries
                .stream() // Skapar en "ström" av data att jobba med
                .filter((country) -> country.toLowerCase().contains("s")) // Lambda som filtrerar
                .toList(); // Samlar ihop resultatet till en ny lista

        System.out.println("Länder med 's' (nya sättet): " + filtered);
    }

    /**
     * Exempel 2: De inbyggda lambda-typerna i Java
     * Java har fyra vanliga lambda-typer som täcker de flesta användningsfall
     */
    public static void builtInLambdaTypes() {
        System.out.println("\n=== INBYGGDA LAMBDA-TYPER ===\n");

        // 1. PREDICATE - Testar ett villkor och returnerar true/false
        // Tänk: "Är detta sant?"
        Predicate<String> hasLetterS = (text) -> {
            return text.toLowerCase().contains("s");
        };
        System.out.println("Innehåller 'Sweden' bokstaven 's'? " + hasLetterS.test("Sweden"));
        System.out.println("Innehåller 'Norway' bokstaven 's'? " + hasLetterS.test("Norway"));

        // 2. SUPPLIER - Levererar/skapar ett värde (tar ingen input)
        // Tänk: "Ge mig något!"
        Supplier<String> greetingSupplier = () -> {
            return "Hej från Sverige!";
        };
        System.out.println("\nVad säger suppliern? " + greetingSupplier.get());

        // 3. CONSUMER - Konsumerar/använder ett värde (returnerar inget)
        // Tänk: "Gör något med detta!"
        Consumer<String> friendlyGreeting = (name) -> {
            System.out.println("Hej " + name + "! Trevligt att träffas!");
        };
        System.out.println("\nConsumer i aktion:");
        friendlyGreeting.accept("Anna");
        friendlyGreeting.accept("Erik");

        // 4. FUNCTION - Tar in ett värde och ger tillbaka ett annat
        // Tänk: "Omvandla detta till något annat!"
        Function<String, Integer> nameLength = (name) -> {
            return name.length();
        };
        System.out.println("\nLängden på 'Stockholm': " + nameLength.apply("Stockholm") + " tecken");
        System.out.println("Längden på 'Göteborg': " + nameLength.apply("Göteborg") + " tecken");
    }

    /**
     * Exempel 3: Egna custom lambdas
     * Du kan också skapa dina egna lambda-typer med egna interfaces
     */
    public static void customLambdaExample() {
        System.out.println("\n=== CUSTOM LAMBDAS ===\n");

        // Exempel på vår egen BankLambda (se BankLambda.java)
        // Den tar namn och saldo och returnerar en sträng
        BankLambda bankInfo = (name, balance) -> {
            return name + " har " + balance + "kr på kontot!";
        };

        System.out.println(bankInfo.printAccount("Lisa", 5000));
        System.out.println(bankInfo.printAccount("Johan", 12500));

        // FÖRKORTAD VERSION av samma lambda!
        // Om din lambda bara har EN rad och ska returnera något,
        // kan du skippa måsvingarna {} och "return"-ordet
        BankLambda shortVersion = (name, balance) ->
            name + " har " + balance + "kr på kontot!";

        System.out.println("\nMed förkortad lambda:");
        System.out.println(shortVersion.printAccount("Emma", 8000));

        // Exempel på en enkel custom lambda utan parametrar
        CustomLambda greet = () -> {
            System.out.println("Hallå! Detta är en custom lambda!");
        };

        System.out.println("\nKör custom lambda:");
        greet.example();
    }

    /**
     * Exempel 4: Använda Predicate för att återanvända logik
     * Istället för att kopiera villkor överallt, kan vi spara dem i en variabel!
     */
    public static void predicateReusabilityExample() {
        System.out.println("\n=== ÅTERANVÄNDBAR LOGIK MED PREDICATE ===\n");

        ArrayList<String> countries = new ArrayList<>();
        countries.add("Sweden");
        countries.add("Norway");
        countries.add("Spain");
        countries.add("France");

        // Här sparar vi vårt villkor i en variabel!
        // Nu kan vi återanvända samma logik på flera ställen
        Predicate<String> containsS = (country) -> {
            return country.toLowerCase().contains("s");
        };

        // Vi kan också skriva samma villkor som en vanlig metod
        // (se metoden hasCondition längre ner)

        System.out.println("Testar vilka länder som innehåller 's':");
        for (String country : countries) {
            if (containsS.test(country)) {
                System.out.println("✓ " + country);
            } else {
                System.out.println("✗ " + country);
            }
        }

        // Alternativt: använd vår metod istället
        System.out.println("\nSamma test med vanlig metod:");
        for (String country : countries) {
            if (hasCondition(country)) {
                System.out.println("✓ " + country);
            } else {
                System.out.println("✗ " + country);
            }
        }
    }

    /**
     * En vanlig metod som gör samma sak som vår Predicate ovan.
     * Visar att lambdas och vanliga metoder kan göra samma sak!
     */
    public static boolean hasCondition(String country) {
        return country.toLowerCase().contains("s");
    }

    /**
     * BONUS: Så här skulle en klass se ut som implementerar CustomLambda
     * Det är detta som lambdas ersätter - mycket mer kod för samma sak!
     */
    public class CustomLambdaImplementation implements CustomLambda {
        @Override
        public void example() {
            System.out.println("Hello from custom lambda!");
        }
    }

    /**
     * Kör alla exempel i ordning
     */
    public static void runAll() {
        basicLambdaExample();
        builtInLambdaTypes();
        customLambdaExample();
        predicateReusabilityExample();
    }
}
