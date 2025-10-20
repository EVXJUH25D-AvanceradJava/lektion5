package me.code;

/**
 * Ett exempel på en custom lambda för bank-relaterade operationer!
 *
 * Denna lambda tar TVÅ parametrar (name och balance) och returnerar en String.
 * Den kan användas för att formatera kontoinformation på olika sätt.
 *
 * Exempel:
 *   BankLambda format = (name, balance) -> name + " har " + balance + "kr";
 *   String info = format.printAccount("Lisa", 5000);
 *   // Resultat: "Lisa har 5000kr"
 */
@FunctionalInterface
public interface BankLambda {
    /**
     * Skapar en sträng med kontoinformation.
     *
     * @param name Namnet på kontoinnehavaren
     * @param balance Saldot på kontot (i kronor)
     * @return En formaterad sträng med kontoinformationen
     */
    String printAccount(String name, int balance);
}
