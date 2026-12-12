import java.time.LocalDate;

public class CurrentAccount extends BankingProduct {
    private double interestPercentage;
    private double balance;
    private double overdraft;

    public CurrentAccount(Client client, String productNumber, LocalDate openingDate, double interestPercentage, double balance, double overdraft) {
        super(client, productNumber, openingDate);
        this.interestPercentage = interestPercentage;
        this.balance = balance;
        this.overdraft = overdraft;
    }

    @Override
    public double calculateMonthlyInterest() {
        double interest = balance * (interestPercentage / 100);
        balance += interest;
        return interest;
    }
}
