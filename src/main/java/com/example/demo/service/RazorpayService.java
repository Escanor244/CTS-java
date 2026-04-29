package com.example.demo.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Map;

@Service
public class RazorpayService {

    @Value("${razorpay.key:}")
    private String key;

    @Value("${razorpay.secret:}")
    private String secret;

    private final RestTemplate rest = new RestTemplate();

    public String createOrder(Double amount) {
        // amount in rupees -> convert to paise
        int paise = (int) Math.round(amount * 100);

        String url = "https://api.razorpay.com/v1/orders";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        if (key != null && !key.isBlank() && secret != null && !secret.isBlank()) {
            String auth = key + ":" + secret;
            String encoded = Base64.getEncoder().encodeToString(auth.getBytes(StandardCharsets.UTF_8));
            headers.set("Authorization", "Basic " + encoded);
        }

        Map<String, Object> body = Map.of(
                "amount", paise,
                "currency", "INR",
                "receipt", "order_rcpt_" + System.currentTimeMillis()
        );

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);

        try {
            ResponseEntity<Map> resp = rest.exchange(url, HttpMethod.POST, entity, Map.class);
            if (resp.getStatusCode().is2xxSuccessful() && resp.getBody() != null) {
                Object id = resp.getBody().get("id");
                return id != null ? id.toString() : null;
            }
        } catch (Exception ex) {
            // For demo purposes, fall back to a mock id
            return "mock_order_" + System.currentTimeMillis();
        }

        return null;
    }
}

