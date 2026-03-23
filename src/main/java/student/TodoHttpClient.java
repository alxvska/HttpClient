package student;

public class TodoHttpClient {

    private static final String BASE_URL = "https://jsonplaceholder.typicode.com/todos";

    public String get(String id) {
        return send(BASE_URL + "/" + id, "GET", null);
    }

    public String getAll() {
        return send(BASE_URL, "GET", null);
    }

    public String post(String body) {
        return send(BASE_URL, "POST", body);
    }

    public String put(String id, String body) {
        return send(BASE_URL + "/" + id, "PUT", body);
    }

    public String delete(String id) {
        return send(BASE_URL + "/" + id, "DELETE", null);
    }

    private String send(String url, String method, String body) {
        try {
            java.net.http.HttpRequest.Builder builder = java.net.http.HttpRequest.newBuilder()
                    .uri(java.net.URI.create(url));

            if (body != null) {
                builder.header("Content-Type", "application/json");
            }

            switch (method) {
                case "GET":    builder.GET(); break;
                case "POST":   builder.POST(java.net.http.HttpRequest.BodyPublishers.ofString(body)); break;
                case "PUT":    builder.PUT(java.net.http.HttpRequest.BodyPublishers.ofString(body)); break;
                case "DELETE": builder.DELETE(); break;
            }

            java.net.http.HttpResponse<String> response = java.net.http.HttpClient.newHttpClient()
                    .send(builder.build(), java.net.http.HttpResponse.BodyHandlers.ofString());

            return response.statusCode()+response.body();

        } catch (Exception e) {
            return "Something went wrong: " + e.getMessage();
        }
    }
}