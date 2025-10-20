package me.code;

/**
 * Ett exempel på hur man skapar sin egen generiska Predicate-lambda!
 *
 * Detta interface är nästan identiskt med Javas inbyggda Predicate<T>,
 * men visar hur man kan skapa egna versioner om man vill.
 *
 * <P> betyder att det är en GENERISK typ - dvs den kan fungera med vilken
 * datatyp som helst (String, Integer, Product, User, etc.)
 *
 * Exempel:
 *   MyPredicateLambda<String> hasS = (text) -> text.contains("s");
 *   boolean result = hasS.test("Sweden"); // true
 *
 *   MyPredicateLambda<Integer> isEven = (num) -> num % 2 == 0;
 *   boolean result2 = isEven.test(4); // true
 */
@FunctionalInterface
public interface MyPredicateLambda<P> {
    /**
     * Testar ett villkor på parametern.
     *
     * @param param Värdet som ska testas
     * @return true om villkoret är uppfyllt, annars false
     */
    boolean test(P param);
}
