package com.example.webhookapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.boot.CommandLineRunner;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;
import java.util.*;

@SpringBootApplication
public class WebhookappApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(WebhookappApplication.class, args);
    }

    @Override
    public void run(String... args) {
        try{
        RestTemplate restTemplate = new RestTemplate();

    String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

    // Request body
    Map<String, String> request = new HashMap<>();
    request.put("name", "John Doe");
    request.put("regNo", "REG12347");
    request.put("email", "john@example.com");

    // API call
    ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);

    Map body = response.getBody();

    String webhook = (String) body.get("webhook");
    String token = (String) body.get("accessToken");

    System.out.println("Webhook: " + webhook);
    System.out.println("Token: " + token);

    // SQL solution
    String finalQuery = "SELECT p.AMOUNT AS SALARY, CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) AS NAME, TIMESTAMPDIFF(YEAR, e.DOB, CURDATE()) AS AGE, d.DEPARTMENT_NAME FROM PAYMENTS p JOIN EMPLOYEE e ON p.EMP_ID = e.EMP_ID JOIN DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID WHERE DAY(p.PAYMENT_TIME) != 1 ORDER BY p.AMOUNT DESC LIMIT 1;";

    // Send answer
    HttpHeaders headers = new HttpHeaders();
    headers.set("Authorization", token);
    headers.setContentType(MediaType.APPLICATION_JSON);

    Map<String, String> submitBody = new HashMap<>();
    submitBody.put("finalQuery", finalQuery);

    HttpEntity<Map<String, String>> entity = new HttpEntity<>(submitBody, headers);

    restTemplate.postForEntity(webhook, entity, String.class);

    System.out.println("Submitted Successfully!");
        } catch (Exception e) {
        e.printStackTrace();
    }

    }
}
