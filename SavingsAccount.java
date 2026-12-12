import java.time.LocalDate;

public class SavingsAccount extends BankingProduct {
    private final double interestPercentage;
    private double balance;

    public SavingsAccount(Client client, String productNumber, LocalDate openingDate, double interestPercentage, double balance) {
        super(client, productNumber, openingDate);
        this.interestPercentage = interestPercentage;
        this.balance = balance;
    }

    @Override
    public double calculateMonthlyInterest() {
        double interest = balance * (interestPercentage / 100);
        balance += interest;
        return interest;
    }
}
