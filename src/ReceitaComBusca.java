import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class ReceitaComBusca {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner sc = new Scanner(System.in);

        System.out.print("Receita aleatória");

        String renderer = "https://www.themealdb.com/api/json/v1/1/random.php";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(renderer)).build();
        HttpResponse <String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println(response.body());



    }
}
