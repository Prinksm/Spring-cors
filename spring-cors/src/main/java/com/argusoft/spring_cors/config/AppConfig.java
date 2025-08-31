package com.argusoft.spring_cors.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

import com.argusoft.spring_cors.car.Wheels;

@Configuration
@ComponentScan("com.argusoft")
@EnableAspectJAutoProxy
public class AppConfig {
    @Bean
    public Wheels frontLeftWheel() {
        return new Wheels ("Front Left");
    }
    @Bean
    public Wheels frontRightWheel() {
        return new Wheels("Front Right");
    }

    @Bean
    public Wheels rearLeftWheel() {
        return new Wheels("Rear Left");
    }

    @Bean
    public Wheels rearRightWheel() {
        return new Wheels("Rear Right");
    }
}
