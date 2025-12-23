package com.example.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.factory.LoginStrategyFactory;
import com.example.demo.model.LoginRequest;
import com.example.demo.service.LoginStrategy;

import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


/**
 * 登录控制器
 */
@RestController
@RequestMapping("/login")
public class LoginController {
    private final LoginStrategyFactory loginStrategyFactory;

    public LoginController(LoginStrategyFactory loginStrategyFactory) {
        this.loginStrategyFactory = loginStrategyFactory;
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        String loginType = request.getLoginType();
        Map<String, Object> params = request.getParams();
        LoginStrategy loginStrategy = loginStrategyFactory.getLoginStrategy(loginType);
        return loginStrategy.execute(params);
    }
}
