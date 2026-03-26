package com.example.test_spring.config;

import com.example.test_spring.service.TestService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TestConfiguration {

    @Bean(name = "my-name-is-bean")
    public TestService getTestServiceBean(){
        TestService testService = new TestService();
        return testService;
    }

}
