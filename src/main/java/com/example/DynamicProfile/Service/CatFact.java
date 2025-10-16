package com.example.DynamicProfile.Service;


import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class CatFact {

    private final RestTemplate restTemplate = new RestTemplate();

    public String getRandomCatFact() {
        String url = "https://catfact.ninja/fact";
        try {
            Map<String, Object> response = restTemplate.getForObject(url, Map.class);
            if (response != null && response.containsKey("fact")) {
                return response.get("fact").toString();
            } else {
                return "No cat fact available right now 🐱";
            }
        } catch (Exception e) {
            return "Error fetching cat fact 😿";
        }
    }

}
