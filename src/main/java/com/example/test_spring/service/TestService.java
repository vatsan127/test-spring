package com.example.test_spring.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
@Service
public class TestService {

    private String testString = null;

    public void loadString(){
        testString = LocalDateTime.now().toString();
    }

    public String getTestString() {
        return testString;
    }
}
