package utils;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.StringReader;
import java.net.HttpURLConnection;
import java.net.URL;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.stream.JsonReader;

public class AIUtils {

    public static JsonObject generateUserData() {
        try {
            // 1. Get API key
            String apiKey = ConfigReader.get("openAIKey");

            // 2. Connect to OpenAI
            URL url = new URL("https://api.openai.com/v1/responses");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("POST");
            conn.setRequestProperty("Authorization", "Bearer " + apiKey);
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            // 3. Request body
            String requestBody =
                    "{"
                  + "\"model\":\"gpt-4.1-mini\","
                  + "\"input\":\"Generate a JSON user with name, username, and email ONLY as JSON, no extra text or markdown\""
                  + "}";

            OutputStream os = conn.getOutputStream();
            os.write(requestBody.getBytes());
            os.flush();

            // 4. Read response
            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                response.append(line);
            }
            conn.disconnect();

            // 5. Extract JSON string
            JsonObject fullResponse = JsonParser.parseString(response.toString()).getAsJsonObject();
            String rawText = fullResponse
                    .getAsJsonArray("output")
                    .get(0)
                    .getAsJsonObject()
                    .getAsJsonArray("content")
                    .get(0)
                    .getAsJsonObject()
                    .get("text")
                    .getAsString();

            // 6. Clean markdown if exists
            rawText = rawText.replaceAll("(?s)```json", "")
                             .replaceAll("```", "")
                             .trim();

            // 7. Parse safely using lenient mode
            JsonReader reader = new JsonReader(new StringReader(rawText));
            reader.setLenient(true);
            JsonObject userJson = JsonParser.parseReader(reader).getAsJsonObject();

            return userJson;

        } catch (Exception e) {
            throw new RuntimeException("Failed to generate AI user JSON", e);
        }
    }
}
