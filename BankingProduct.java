import java.time.LocalDate;

public abstract class BankingProduct {
    protected Client client;
    protected String productNumber;
    protected LocalDate openingDate;

    public BankingProduct(Client client, String productNumber, LocalDate openingDate) {
        this.client = client;
        this.productNumber = productNumber;
        this.openingDate = openingDate;
    }

    public abstract double calculateMonthlyInterest();
}
