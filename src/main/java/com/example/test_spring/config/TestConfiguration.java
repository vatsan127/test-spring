package com.example.test_spring.config;

import com.example.test_spring.service.TestService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

@Configuration
public class TestConfiguration {

    @Bean(name = "my-name-is-bean")
    public TestService getTestServiceBean(){
        TestService testService = new TestService();
        return testService;
    }















    @Bean(name = "my-name-is-bean1")
    public TestService getTestServiceBean1(){
        TestService testService = new TestService();
        return testService;
    }

    @Bean
    public RestClient getRestClient() {
        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(30_000);
        requestFactory.setReadTimeout(60_000);
        return RestClient.builder()
                .requestFactory(requestFactory)
                .build();
    }

}
