public class InputValidator {
    public boolean isValidCurrencyCode(String code) {
        return code != null && code.length() == 3 && code.matches("[A-Z]{3}");
    }

    public boolean isValidAmount(double amount) {
        return amount > 0;
    }
}
