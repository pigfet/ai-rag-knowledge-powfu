package com.chd.powfu.dev.tech.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Configuration;

/**
 * @className: Application
 * @author: powfu
 * @date: 6/4/2026 下午5:10
 * @Version: 1.0
 * @description:
 */
@Configuration
@SpringBootApplication(scanBasePackages = {"com.chd.powfu.dev.tech"})
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class);
    }
}
