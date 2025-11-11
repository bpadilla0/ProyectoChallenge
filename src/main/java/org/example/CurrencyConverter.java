package org.example;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
public class CurrencyConverter {


        private static final String API_KEY = "a24d15a144c7f3ce90c9acad";
        private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/";

        public double getExchangeRate(String baseCurrency, String targetCurrency) throws Exception {
            String url = BASE_URL + API_KEY + "/latest/" + baseCurrency;

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();
            JsonObject rates = json.getAsJsonObject("conversion_rates");

            return rates.get(targetCurrency).getAsDouble();
        }

        public double convert(String baseCurrency, String targetCurrency, double amount) throws Exception {
            double rate = getExchangeRate(baseCurrency, targetCurrency);
            return amount * rate;
        }
    }