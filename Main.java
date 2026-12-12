import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        // Crear un objeto Cliente
        Client client = new Client("123456789", "Juan Perez", "juan@example.com", "1234567890", "Calle 123");
        LocalDate openingDate = LocalDate.of(2024, 3, 12);

        SavingsAccount savingsAccount = new SavingsAccount(client, "001", openingDate, 1.5, 1000.0);
        double savingsAccountInterest = savingsAccount.calculateMonthlyInterest();
        System.out.println("Intereses de la cuenta de ahorro: $" + savingsAccountInterest);

        FixedTermSavingsCertificate cdt = new FixedTermSavingsCertificate(client, "002", openingDate, 12, 5000.0, 2.0);
        double interestsCDT = cdt.calculateMonthlyInterest();
        System.out.println("Intereses del CDT: $" + interestsCDT);

        CreditCard creditCard = new CreditCard(client, "003", openingDate, LocalDate.of(2025, 3, 12), 3.5, 2000.0,
                500.0);
        double creditCardInterest = creditCard.calculateMonthlyInterest();
        System.out.println("Intereses de la tarjeta de credito: $" + creditCardInterest);

        // Obtener y mostrar información del cliente utilizando getters
        System.out.println("\nInformación del cliente:");
        System.out.println("Documento de Identidad: " + client.getIdentificationDocument());
        System.out.println("Nombre: " + client.getName());
        System.out.println("Correo Electrónico: " + client.getEmail());
        System.out.println("Número de Celular: " + client.getCellPhoneNumber());
        System.out.println("Dirección: " + client.getAddress());

        // Modificar información del cliente utilizando setters
        client.setEmail("nuevo_correo@example.com");
        client.setAddress("Nueva dirección, Calle 456");

        // Mostrar la información actualizada del cliente
        System.out.println("\nInformación actualizada del cliente:");
        System.out.println("Correo Electrónico: " + client.getEmail());
        System.out.println("Dirección: " + client.getAddress());
    }
}
