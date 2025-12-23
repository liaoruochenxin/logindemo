package com.example.demo.config;
import com.example.demo.service.impl.PasswordLoginStrategy;
import com.example.demo.service.impl.SmsLoginStrategy;
import com.example.demo.service.impl.WechatLoginStrategy;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.demo.service.LoginStrategy;

/**
 * 策略Bean配置
 */
@Configuration
public class StrategyConfig {

    @Bean("passwordStrategy")
    public LoginStrategy passwordLoginStrategy() {
        return new PasswordLoginStrategy();
    }

    @Bean("wechatStrategy")
    public LoginStrategy wechatLoginStrategy() {
        return new WechatLoginStrategy();
    }

    @Bean("smsStrategy")
    public LoginStrategy smsLoginStrategy() {
        return new SmsLoginStrategy();
    }
}
