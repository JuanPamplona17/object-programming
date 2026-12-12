import java.time.LocalDate;

public class CreditCard extends BankingProduct {
    private LocalDate expirationDate;
    private double interest;
    private double quota;
    private double valueUsed;

    public CreditCard(Client client, String cardNumber, LocalDate openingDate, LocalDate expirationDate, double interest, double quota, double valueUsed) {
        super(client, cardNumber, openingDate);
        this.expirationDate = expirationDate;
        this.interest = interest;
        this.quota = quota;
        this.valueUsed = valueUsed;
    }

    @Override
    public double calculateMonthlyInterest() {
        double interests = valueUsed * (interest / 100);
        return interests;
    }
}
