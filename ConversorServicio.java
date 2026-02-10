import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ConversorServicio {

    private static final String API_KEY = "TU_API_KEY_AQUI";

    public double convertir(int opcion, double valor) {
        try {
            String base = "";
            String destino = "";

            switch (opcion) {
                case 1: base = "USD"; destino = "COP"; break;
                case 2: base = "COP"; destino = "USD"; break;
                case 3: base = "USD"; destino = "BRL"; break;
                case 4: base = "BRL"; destino = "USD"; break;
                case 5: base = "USD"; destino = "ARS"; break;
                case 6: base = "ARS"; destino = "USD"; break;
                default: return -1;
            }

            double tasa = obtenerTasa(base, destino);
            return valor * tasa;

        } catch (Exception e) {
            System.out.println("Error en la conversión: " + e.getMessage());
            return -1;
        }
    }

    private double obtenerTasa(String base, String destino) throws IOException, InterruptedException {
        String url = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/pair/" + base + "/" + destino;

        HttpClient cliente = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> respuesta = cliente.send(request, HttpResponse.BodyHandlers.ofString());

        JsonObject json = JsonParser.parseString(respuesta.body()).getAsJsonObject();
        return json.get("conversion_rate").getAsDouble();
    }
}
