import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class BuscadorDePiadas {

    private static final String URL_API = "https://api.chucknorris.io/jokes/random";

    public static void main(String[] args) throws IOException, InterruptedException {
        System.out.println("Buscando uma nova piada na internet...");

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(URL_API))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            System.out.println("--- PIADA ENCONTRADA! (Status 200 ok) ---");

            String jsonResposta = response.body();
            String piada = extrairValorDoJson(jsonResposta, "value");

            System.out.println("\n--- PIADA ---");
            System.out.println(piada);
        } else {
            System.out.println("Falha ao buscar a piada. Código: " + response.statusCode());
        }
    }

    private static String extrairValorDoJson(String json, String chave) {
        try {
            return json.split("\"" + chave + "\"")[1].split(":")[1].split("\"")[1];
        } catch (Exception e) {
            return "Erro ao parsear JSON";
        }
    }
}
