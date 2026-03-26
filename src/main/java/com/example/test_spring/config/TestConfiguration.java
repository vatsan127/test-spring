package com.example.test_spring.config;

import com.example.test_spring.service.TestService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TestConfiguration {

    private static final Logger log = LoggerFactory.getLogger(TestConfiguration.class);

    @Bean(name = "my-name-is-bean")
    public TestService getTestServiceBean(){
        TestService testService = new TestService();
        log.info("getTestServiceBean :: '{}'", testService.hashCode());
        return testService;
    }

}
