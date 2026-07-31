package com.shareplate.backend;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class GeminiService {

    @Value("${gemini.api.key}")
    private String apiKey;

    public String analyzeFood(String foodTitle) {
        try {
            // Updated Gemini API URL
            String url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.6-flash:generateContent?key=" + apiKey;

            RestTemplate restTemplate = new RestTemplate();

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            String prompt = "Analyze this food item: '" + foodTitle + "'. Estimate its typical shelf life/freshness window in hours and categorize if it's generally Veg or Non-Veg. Keep the response very concise (max 2 lines).";

            Map<String, Object> textPart = Map.of("text", prompt);
            Map<String, Object> contentsObj = Map.of("parts", List.of(textPart));
            Map<String, Object> requestBody = Map.of("contents", List.of(contentsObj));

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

            ResponseEntity<Map> response = restTemplate.postForEntity(url, entity, Map.class);
            
            // Extract AI response text
            List candidateList = (List) response.getBody().get("candidates");
            Map firstCandidate = (Map) candidateList.get(0);
            Map content = (Map) firstCandidate.get("content");
            List parts = (List) content.get("parts");
            Map firstPart = (Map) parts.get(0);

            return (String) firstPart.get("text");

        } catch (Exception e) {
            e.printStackTrace(); // Logs error in Terminal for easy debugging
            return "AI Analysis unavailable at the moment.";
        }
    }
}