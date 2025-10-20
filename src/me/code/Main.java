package me.code;

import me.code.streams.Streams;

/**
 * Huvudklassen för lektion 5 - Lambdas och Streams!
 *
 * Den här lektionen täcker:
 * - Lambdas (korta funktioner som kan skickas runt)
 * - Inbyggda lambda-typer: Function, Predicate, Consumer, Supplier
 * - Egna lambdas med @FunctionalInterface
 * - Streams (smidiga sätt att jobba med samlingar av data)
 */
public class Main {

    public static void main(String[] args) {
        // Välj vilket exempel du vill köra genom att avkommentera raden!

        // === LAMBDA EXEMPEL ===
        // Kör ALLA lambda-exempel:
        // Lambdas.runAll();

        // Eller kör enskilda exempel:
        // Lambdas.basicLambdaExample();
        // Lambdas.builtInLambdaTypes();
        // Lambdas.customLambdaExample();
        // Lambdas.predicateReusabilityExample();

        // === STREAM EXEMPEL ===
        // Kör ALLA stream-exempel:
        // Streams.runAll();

        // Eller kör enskilda exempel:
        // Streams.basicStreamExample();
        // Streams.userExample();
        Streams.productExample();

        // === TIPS ===
        // Vill du se allt på en gång? Avkommentera dessa två:
        // Lambdas.runAll();
        // Streams.runAll();
    }
}
