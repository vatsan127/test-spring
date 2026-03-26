package com.example.test_spring.controller;

import com.example.test_spring.service.TestService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    private static final Logger log = LoggerFactory.getLogger(TestController.class);
    private final TestService testService;

    public TestController(TestService testService) {
        this.testService = testService;
    }

    @GetMapping("/test")
    public ResponseEntity<String> testController1(){
        var result = testService.getTestString();
        log.info("'{}' :: TC :: result :'{}'",testService.hashCode(), result);
        return ResponseEntity.ok(result);
    }

}
