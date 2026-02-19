package servicos;

import com.google.gson.Gson;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import  models.Moedas;

public class ConsultaMoeda {
    public Moedas buscaMoeda(String moedaBase){
        String apiKey = "9c16f3eefc571e3e5d6cec0c";
        String endereco = "https://v6.exchangerate-api.com/v6/%s/latest/%s"
                .formatted(apiKey, moedaBase);

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(endereco))
                .build();

        try {
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());

            return new Gson().fromJson(response.body(), Moedas.class);
        } catch (Exception e){
            throw new RuntimeException("Não consegui obter as taxas de conversão.");
        }

    }
}
