package com.example.webhooksolver.service;

import com.example.webhooksolver.model.WebhookResponse;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.HashMap;
import java.util.Map;

@Service
public class WebhookService {
    private final RestTemplate restTemplate = new RestTemplate();

    public void executeFlow() {
        // Step 1: Generate webhook
        String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("name", "John Doe");
        requestBody.put("regNo", "REG12347");
        requestBody.put("email", "john@example.com");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<WebhookResponse> response = restTemplate.postForEntity(url, entity, WebhookResponse.class);
        if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
            String webhookUrl = response.getBody().getWebhook();
            String accessToken = response.getBody().getAccessToken();
            // Step 2: Solve SQL problem
            String finalQuery = solveSqlProblem("REG12347");
            // Step 3: Submit solution
            submitSolution(webhookUrl, accessToken, finalQuery);
        }
    }

    private String solveSqlProblem(String regNo) {
        // Odd last two digits → Question 1, Even → Question 2
        String lastTwo = regNo.substring(regNo.length() - 2);
        int num = Integer.parseInt(lastTwo);
     if (num % 2 == 1) {
         // Final SQL for Question 1
         return "SELECT p.AMOUNT AS SALARY, " +
             "CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) AS NAME, " +
             "FLOOR(DATEDIFF(CURRENT_DATE, e.DOB) / 365.25) AS AGE, " +
             "d.DEPARTMENT_NAME " +
             "FROM PAYMENTS p " +
             "JOIN EMPLOYEE e ON p.EMP_ID = e.EMP_ID " +
             "JOIN DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID " +
             "WHERE DAY(p.PAYMENT_TIME) <> 1 " +
             "ORDER BY p.AMOUNT DESC LIMIT 1;";
        } else {
         // TODO: Replace with your SQL for Question 2
         return "SELECT * FROM question2_table;";
        }
    }

    private void submitSolution(String webhookUrl, String accessToken, String finalQuery) {
    String submitUrl = "https://bfhldevapigw.healthrx.co.in/hiring/testWebhook/JAVA";
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    headers.set("Authorization", accessToken); // Use JWT token in Authorization header
    Map<String, String> body = new HashMap<>();
    body.put("finalQuery", finalQuery);
    HttpEntity<Map<String, String>> entity = new HttpEntity<>(body, headers);
    restTemplate.postForEntity(submitUrl, entity, String.class);
    }
}
