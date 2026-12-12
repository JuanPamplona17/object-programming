import java.time.LocalDate;

public class FixedTermSavingsCertificate extends BankingProduct {
    private int numberMonths;
    private double amount;
    private double monthlyInterest;

    public FixedTermSavingsCertificate(Client client, String numberCDT, LocalDate openingDate, int numberMonths,
            double amount, double monthlyInterest) {
        super(client, numberCDT, openingDate);
        this.numberMonths = numberMonths;
        this.amount = amount;
        this.monthlyInterest = monthlyInterest;
    }

    @Override
    public double calculateMonthlyInterest() {
        double interest = amount * (monthlyInterest / 100) * numberMonths;
        return interest;
    }

    public double calculateFinalValue() {
        return amount + calculateMonthlyInterest();
    }
}