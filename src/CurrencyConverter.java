import com.google.gson.JsonElement;
import com.google.gson.JsonParser;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class CurrencyConverter {
    private static final String API_KEY = "fffa5a8f4bd3ebf221c1b547";
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/";

    public double convert(String fromCurrency, String toCurrency, double amount) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        String url = BASE_URL + fromCurrency;
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        JsonParser jsonParser = new JsonParser();
        JsonElement jsonElement = jsonParser.parse(response.body());

        double conversionRate = jsonElement.getAsJsonObject()
                .get("conversion_rates")
                .getAsJsonObject()
                .get(toCurrency)
                .getAsDouble();

        return amount * conversionRate;
    }
}
