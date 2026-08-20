import java.util.Scanner;

public class CurrencyConverter {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== Currency Converter ===");
        System.out.println("Available currencies: USD, EUR, GBP, INR, JPY");

        // Get base currency
        System.out.print("Enter base currency: ");
        String baseCurrency = input.nextLine().toUpperCase();

        // Get target currency
        System.out.print("Enter target currency: ");
        String targetCurrency = input.nextLine().toUpperCase();

        // Get amount
        System.out.print("Enter amount: ");
        double amount = input.nextDouble();

        // Exchange rates relative to USD
        double baseRate = getRate(baseCurrency);
        double targetRate = getRate(targetCurrency);

        // Check if currencies are valid
        if (baseRate == -1 || targetRate == -1) {
            System.out.println("Invalid currency entered.");
        } else {
            // Convert base currency to USD, then USD to target currency
            double amountInUSD = amount / baseRate;
            double convertedAmount = amountInUSD * targetRate;

            System.out.printf(
                "%.2f %s = %.2f %s%n",
                amount,
                baseCurrency,
                convertedAmount,
                targetCurrency
            );
        }

        input.close();
    }

    // Returns exchange rate relative to USD
    public static double getRate(String currency) {

        switch (currency) {

            case "USD":
                return 1.0;

            case "EUR":
                return 0.92;

            case "GBP":
                return 0.79;

            case "INR":
                return 83.50;

            case "JPY":
                return 149.00;

            default:
                return -1;
        }
    }
}