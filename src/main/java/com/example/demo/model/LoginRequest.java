package com.example.demo.model;

import java.util.Map;

import lombok.Data;

/**
 * 登录请求参数
 */
@Data
public class LoginRequest {
    /**
     * 登录类型
     */
    private String loginType;

    /**
     * 登录参数
     */
    private Map<String, Object> params;
}
