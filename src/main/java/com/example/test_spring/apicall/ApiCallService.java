package com.example.test_spring.apicall;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
public class ApiCallService {

    private static final Logger log = LoggerFactory.getLogger(ApiCallService.class);

    private final RestClient restClient;

    public ApiCallService(RestClient restClient) {
        this.restClient = restClient;
    }

    public void sendApiCall() {
        log.info("API Call Started");
        try (ExecutorService executorService = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 5; i++) {
                executorService.submit(() -> {
                    try {
                        String response = restClient.get().uri("http://localhost:8080/test").accept(MediaType.APPLICATION_JSON).retrieve().body(String.class);
                        log.info("sendApiCall :: response - '{}'", response);
                    } catch (Exception e) {
                        log.error("Error : ",e);
                    }
                });
            }
        }
        log.info("API Call Completed!");
    }

}
