import java.net.http.*;
import java.net.URI;
import java.net.http.HttpResponse.BodyHandlers;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;


public class DifferentPersonas1 {
    private static final String API_KEY = "";
    //models/gemini-2.5-flash-preview-09-2025
    private static final String ENDPOINT = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash-preview-09-2025:generateContent";



    /*Techniques Used:

        Role Assignment: Specified a persona (e.g., witty marketer, academic) for each version to control tone and perspective.
        Structured Outputs: Requested clear labels and separation lines for consistency and readability.
        Zero-shot Prompting: No prior examples were given; the personas guided the style naturally.
*/

    public static void main(String[] args) throws IOException, InterruptedException {
       
        String text = Files.readString(Paths.get("example1.txt"));

       
        String requestBody = "{ \"contents\": [{ \"parts\": [{ \"text\": \"" 
                + text.replace("\"", "\\\"") 
                + "\" }] }] }";

        
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(ENDPOINT + "?key=" + API_KEY))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();

        HttpResponse<String> response = client.send(request, BodyHandlers.ofString());

    
        System.out.println("Response from Gemini:");
        //System.out.println(response.body());

        String raw = response.body();

      
        String extracted = "";
        int start = raw.indexOf("\"text\":");
        if (start != -1) {
            start = raw.indexOf("\"", start + 7) + 1;
            int end = raw.indexOf("\"", start);
            extracted = raw.substring(start, end).replace("\\n", "\n").replace("\\\"", "\"");
        } else {
            extracted = raw; // fallback
        }

 
        System.out.println("\n--- Persona Summaries ---\n");
        String[] sections = extracted.split("\\n\\n");
        for (String section : sections) {
            System.out.println(section.trim());
            System.out.println("------------------------------");
        }
    }
}
