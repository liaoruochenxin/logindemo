package com.example.demo.service;

import java.util.Map;

/**
 * 登录接口策略 
 */
public interface LoginStrategy {
    // 登录类型标识 如 'wechat'、'password'
    String getLoginType();

    //登录方法，参数用Map传递不同登录方式的参数
    String execute(Map<String, Object> params);
}
