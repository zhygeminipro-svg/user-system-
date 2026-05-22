package com.zhy.user_system.controller;

import com.zhy.user_system.entity.User;
import com.zhy.user_system.mapper.UserMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final UserMapper userMapper;

    public HelloController(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello Spring Boot";
    }
}