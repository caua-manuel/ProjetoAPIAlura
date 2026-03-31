import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class LivroComBusca {
    private static final String API_KEY = "AIzaSyA9gEtsHiQalZY3mAFoYDZPimReGTMJczk"; // Replace with your actual API key
    private static final String SEARCH_URL = "https://www.googleapis.com/books/v1/volumes?q=";

    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um nome de livro: ");
        String searchTerm = scanner.nextLine();
        scanner.close();

        // Format the search term for the URL
        String formattedSearchTerm = searchTerm.replace(" ", "+");
        String urlString = SEARCH_URL + formattedSearchTerm + "&key=" + API_KEY;

        // Create an HttpClient
        HttpClient client = HttpClient.newHttpClient();

        // Build the HttpRequest
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(urlString))
                .build();

        // Send the request and get the response
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        // Print the status code and response body (which will be a JSON string)
        System.out.println("Status Code: " + response.statusCode());
        System.out.println("Response Body: " + response.body());

        // You would then use a JSON library (like Gson or Jackson) to parse the response
        // into Java objects for further use.
    }
}
