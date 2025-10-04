import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;
import org.json.JSONObject; // You need JSON library (see note below)

public class CurrencyConverter {

    // Method to fetch exchange rate from API
    public static double getExchangeRate(String baseCurrency, String targetCurrency, double amount) {
        try {
            String urlStr = "https://api.exchangerate.host/convert?from=" + baseCurrency
                            + "&to=" + targetCurrency + "&amount=" + amount;

            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            // Parse JSON response
            JSONObject json = new JSONObject(response.toString());
            return json.getDouble("result"); // Extract the converted result

        } catch (Exception e) {
            System.out.println("⚠️ Error fetching exchange rate: " + e.getMessage());
            return -1;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("🌍 Welcome to the Currency Converter!");

        // Get base currency
        System.out.print("Enter base currency code (e.g., USD, INR, EUR): ");
        String baseCurrency = sc.next().toUpperCase();

        // Get target currency
        System.out.print("Enter target currency code (e.g., USD, INR, EUR): ");
        String targetCurrency = sc.next().toUpperCase();

        // Get amount
        System.out.print("Enter amount to convert: ");
        double amount = sc.nextDouble();

        // Perform conversion
        double convertedAmount = getExchangeRate(baseCurrency, targetCurrency, amount);

        // Display result
        if (convertedAmount != -1) {
            System.out.printf("✅ %.2f %s = %.2f %s\n", amount, baseCurrency, convertedAmount, targetCurrency);
        } else {
            System.out.println("❌ Conversion failed. Please try again later.");
        }

        sc.close();
    }
}
