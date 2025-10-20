package me.code;

/**
 * Ett exempel på ett eget custom lambda-interface!
 *
 * @FunctionalInterface betyder att detta interface bara får ha EN metod.
 * Det är detta som gör att vi kan använda det som en lambda.
 *
 * Denna lambda tar INGA parametrar och returnerar INGET (void).
 * Tänk på den som en enkel "knapp" du kan trycka på för att köra kod.
 */
@FunctionalInterface
public interface CustomLambda {
    /**
     * En enkel metod utan parametrar och ingen retur-värde.
     * Perfekt för att köra en bit kod, typ skriva ut något eller starta en process.
     */
    void example();
}
