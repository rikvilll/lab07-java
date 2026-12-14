package lab07;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.time.Duration;

public class Exercise06Demo {
    private static void sendGet(String url, long timeoutSeconds) {
        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(timeoutSeconds))
                .build();

        try {
            URI uri = URI.create(url);
            HttpRequest request = HttpRequest.newBuilder(uri)
                    .timeout(Duration.ofSeconds(timeoutSeconds))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            int status = response.statusCode();

            if (status < 200 || status >= 300) {
                System.out.println("HTTP error: " + status);
                return;
            }

            String body = response.body();
            String preview = body.length() > 200 ? body.substring(0, 200) : body;
            System.out.println("status: " + status);
            System.out.println("body: " + preview);
        } catch (IllegalArgumentException e) {
            System.out.println("Request failed: invalid URL (" + e.getMessage() + ")");
        } catch (HttpTimeoutException e) {
            System.out.println("Request failed: timeout");
        } catch (IOException e) {
            System.out.println("Request failed: connection error");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Request failed: interrupted");
        }
    }

    public static void main(String[] args) {
        // 1. Успешный запрос (Open-Meteo для Бишкека)
        sendGet("https://api.open-meteo.com/v1/forecast?latitude=42.87&longitude=74.59&current_weather=true", 5);

        // 2. Некорректный URL
        sendGet("not a valid url", 5);

        // 3. Несуществующий путь (ожидаем HTTP error: 404)
        sendGet("https://api.open-meteo.com/v1/nonexistent-endpoint", 5);
    }
}