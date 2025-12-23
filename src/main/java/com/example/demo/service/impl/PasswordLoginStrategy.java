package com.example.demo.service.impl;

import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.demo.service.LoginStrategy;

/**
 * 用户名密码策略
 */
// @Service
public class PasswordLoginStrategy implements LoginStrategy {

    @Override
    public String getLoginType() {
        return "password";
    }

    @Override
    public String execute(Map<String, Object> params) {
        String username = (String) params.get("username");
        String password = (String) params.get("password");
        // 模拟从数据库获取密码并校验
        if (!"123456".equals(password)) {
            throw new IllegalArgumentException("密码错误");
        }
        // 模拟用户校验
        checkUserLocked(username);
        return "登录成功（用户名密码）";
    }

    private void checkUserLocked(String username) {
        // 调用用户服务检查账号是否被锁定
        System.out.println("检查" + username + "是否被锁定");
    }

}
