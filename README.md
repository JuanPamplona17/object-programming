# Sistema Bancario en Java (POO)

Proyecto de **Programación Orientada a Objetos** en Java que modela un cliente y distintos productos bancarios aplicando abstracción, herencia y polimorfismo.

## Archivos

- `Client.java`: representa al cliente (`identificationDocument`, `name`, `email`, `cellPhoneNumber`, `address`) con getters y setters.
- `BankingProduct.java`: clase abstracta base (`client`, `productNumber`, `openingDate`) con el método abstracto `calculateMonthlyInterest()`.
- `SavingsAccount.java`: cuenta de ahorros; calcula el interés mensual sobre el saldo y lo suma al balance.
- `CurrentAccount.java`: cuenta corriente con cupo de sobregiro (`overdraft`) e interés mensual sobre el saldo.
- `FixedTermSavingsCertificate.java`: certificado de depósito a término fijo (CDT); calcula intereses según número de meses y monto (`calculateFinalValue()`).
- `CreditCard.java`: tarjeta de crédito con fecha de expiración, cupo y monto utilizado (`valueUsed`); calcula el interés mensual sobre el valor usado.
- `Main.java`: clase de prueba que crea un cliente y productos bancarios, calcula sus intereses y demuestra el uso de getters y setters.

## Requisitos

- Java (JDK).

## Cómo compilar y ejecutar

```bash
javac *.java
java Main
```
