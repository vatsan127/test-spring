package com.example.test_spring;

import com.example.test_spring.apicall.ApiCallService;
import com.example.test_spring.service.TestService;
import jakarta.annotation.PostConstruct;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TestSpringApplication implements CommandLineRunner {

    private final TestService testService;
    private final ApiCallService apiCallService;

    public TestSpringApplication(TestService testService, ApiCallService apiCallService) {
        this.testService = testService;
        this.apiCallService = apiCallService;
    }

    public static void main(String[] args) {
        SpringApplication.run(TestSpringApplication.class, args);
    }

    @PostConstruct
    public void init() {
        testService.loadString();
    }

    @Override
    public void run(String... args) throws Exception {
        apiCallService.sendApiCall();
    }
}
