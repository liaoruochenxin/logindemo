package com.example.demo.factory;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.example.demo.service.LoginStrategy;

/**
 * 登录策略工厂
 * 
 */
@Component
public class LoginStrategyFactory {
    private final Map<String, LoginStrategy> strategyMap;

    // 通过Spring依赖注入获取所有LoginStrategy实现类
    public LoginStrategyFactory(Map<String, LoginStrategy> strategyMap) {
        this.strategyMap = new HashMap<>();
        strategyMap.forEach((beanName, strategy) -> 
            this.strategyMap.put(strategy.getLoginType(), strategy)
        );
    }

    public LoginStrategy getLoginStrategy(String loginType) {
        LoginStrategy loginStrategy = strategyMap.get(loginType);
        if (loginStrategy == null) {
            throw new IllegalArgumentException("不支持的登陆类型:" + loginType);
        }
        return loginStrategy;
    }
}
