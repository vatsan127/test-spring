package com.example.test_spring;

import com.example.test_spring.service.TestService;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TestSpringApplication {

    private static final Logger log = LoggerFactory.getLogger(TestSpringApplication.class);
    private final TestService testService;

    public TestSpringApplication(TestService testService) {
        this.testService = testService;
    }

    public static void main(String[] args) {
		SpringApplication.run(TestSpringApplication.class, args);
	}

    @PostConstruct
    public void init(){
        testService.loadString();
        log.info("Test service init success");
    }

}
