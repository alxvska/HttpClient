package student;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

public class TarotHttpClient {

    private static final String BASE_URL = "https://tarotapi.dev/api/v1/cards/random?n=3";

    public String getRandomCards() {
        int[] status = new int[1];
        String raw = send(BASE_URL, status);
        return "Status: " + status[0] + "\n\n" + format(raw);
    }

    private String format(String json) {
        try {
            JsonObject root = new Gson().fromJson(json, JsonObject.class);
            JsonArray cards = root.getAsJsonArray("cards");

            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < cards.size(); i++) {
                JsonObject card = cards.get(i).getAsJsonObject();
                String name    = card.get("name").getAsString();
                String meaning = card.get("meaning_up").getAsString();

                sb.append(" ").append(name).append("\n");
                sb.append(" ").append(meaning).append("\n\n");
            }
            return sb.toString();

        } catch (Exception e) {
            return "Something went wrong: " + e.getMessage();
        }
    }

    private String send(String url, int[] status) {
        try {
            java.net.http.HttpRequest request = java.net.http.HttpRequest.newBuilder()
                    .uri(java.net.URI.create(url))
                    .GET()
                    .build();

            java.net.http.HttpResponse<String> response = java.net.http.HttpClient.newHttpClient()
                    .send(request, java.net.http.HttpResponse.BodyHandlers.ofString());

            status[0] = response.statusCode();
            return response.body();

        } catch (Exception e) {
            status[0] = -1;
            return "Something went wrong: " + e.getMessage();
        }
    }
}