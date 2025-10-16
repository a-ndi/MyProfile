package com.example.DynamicProfile.Controller;


import com.example.DynamicProfile.Service.CatFact;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class ProfileController {


        @Autowired
        private CatFact catFactService;

        @GetMapping("/me")
        public Map<String, Object> getProfile() {
            Map<String, Object> response = new LinkedHashMap<>();

            Map<String, String> user = new LinkedHashMap<>();
            user.put("email", "ndifrekedem1@gmail.com");
            user.put("name", "EndyE");
            user.put("stack", "Java/Spring Boot");


            String fact = catFactService.getRandomCatFact();
            //String timestamp = Instant.now().toString();

            response.put("status", "success");
            response.put("user", user);
            response.put("timestamp", DateTimeFormatter.ISO_INSTANT.format(Instant.now()));
            response.put("fact", fact);

            return response;

    }
}
