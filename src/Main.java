import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CurrencyConverter converter = new CurrencyConverter();
        InputValidator validator = new InputValidator();

        System.out.println("""
                Bienvenido al conversor de monedas, ingresa el codigod e 3 letras de la moneda que deseas convertir
                (Por ejemplo: USD, EUR, GBP, JPY, AUD, CAD, CHF, CNY, SEK, NZD):
                """);

        String fromCurrency = scanner.nextLine().trim().toUpperCase();
        if(!validator.isValidCurrencyCode(fromCurrency)){
            System.out.println("El codigo de moneda debe tener 3 letras. Por favor, intenta nuevamente.");
            scanner.close();
            return;
        }

        System.out.println("Ingresa el codigo de 3 letras de la moneda a la que deseas convertir");
        String toCurrency = scanner.nextLine().trim().toUpperCase();
        if (!validator.isValidCurrencyCode(toCurrency)){
            System.out.println("El codigo de moneda debe tener 3 letras. Por favor, intenta nuevamente.");
            scanner.close();
            return;
        }

        System.out.println("Ingresa la cantidad que deseas convertir:");
        if (!scanner.hasNextDouble()){
            System.out.println("La cantidad debe ser un numero valido. Por favor, intenta nuevamente.");
            scanner.close();
            return;
        }

        double amount = scanner.nextDouble();
        if (!validator.isValidAmount(amount)){
            System.out.println("La cantidad debe ser un numero positivo. Por favor, intenta nuevamente.");
            scanner.close();
            return;
        }

        try {
            double result = converter.convert(fromCurrency, toCurrency, amount);
            System.out.printf("%.2f %s son %.2f %s%n", amount, fromCurrency, result, toCurrency);
        } catch (Exception e) {
            System.out.println("Ocurrio un error al realizar la conversion: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}