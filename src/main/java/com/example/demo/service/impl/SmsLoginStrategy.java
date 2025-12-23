package com.example.demo.service.impl;

import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.demo.service.LoginStrategy;

/**
 * 手机号策略
 */
// @Service
public class SmsLoginStrategy implements LoginStrategy {

    @Override
    public String getLoginType() {
        return "sms";
    }

    @Override
    public String execute(Map<String, Object> params) {
        String phone = (String) params.get("phone");
        String code = (String) params.get("code");
        // 模拟验证码（实际应从Redis获取）
        if (!"666666".equals(code)) {
            throw new IllegalArgumentException("验证码错误");
        }
        // 模拟用户校验
        checkPhoneRegistered(phone);
        return "登录成功（手机号）";
    }

    private void checkPhoneRegistered(String phone) {
        // 检查手机号是否已注册
        System.out.println("检查手机号"+phone+"是否已注册");
    }

}
