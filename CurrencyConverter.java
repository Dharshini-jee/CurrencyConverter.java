import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CurrencyConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        Map<String, Double> rates = new HashMap<>();
        rates.put("USD", 1.0);       
        rates.put("EUR", 0.93);      
        rates.put("INR", 83.0);      
        rates.put("GBP", 0.78);      
        rates.put("JPY", 150.25);    
        rates.put("AUD", 1.55);     

        System.out.println("Welcome to Currency Converter!");
        System.out.println("Available currencies: USD, EUR, INR, GBP, JPY, AUD");
        System.out.print("Enter base currency (e.g. USD): ");
        String base = sc.next().toUpperCase();

        System.out.print("Enter target currency (e.g. INR): ");
        String target = sc.next().toUpperCase();

        
        if (!rates.containsKey(base) || !rates.containsKey(target)) {
            System.out.println(" Invalid currency entered!");
            sc.close();
            return;
        }

        System.out.print("Enter amount in " + base + ": ");
        double amount = sc.nextDouble();

        
        double amountInUSD = amount / rates.get(base);       
        double convertedAmount = amountInUSD * rates.get(target); 

        
        System.out.printf(" %.2f %s = %.2f %s%n", amount, base, convertedAmount, target);

        sc.close();
    }
}