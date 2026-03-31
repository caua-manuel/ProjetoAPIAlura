import java.io.IOException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.util.Scanner;
import java.net.http.HttpResponse;
import java.net.URI;

public class CriptomoedaComBusca {
    public static void main(String[] args) throws IOException , InterruptedException {

        Scanner sc = new Scanner(System.in);
        System.out.println("Digite qual criptomoeda você gostaria de ver: ");
        var cripmoeda = sc.nextLine();

        String chave = "CG-t6qfuwgKFiJvgP5gTAjbK8Ef";
        String endereco = "https://api.coingecko.com/api/v3/simple/price?vs_currencies=usd&ids=" + cripmoeda + "&x_cg_demo_api_key=" + chave;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(endereco)).build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println(response.body());





    }
}
