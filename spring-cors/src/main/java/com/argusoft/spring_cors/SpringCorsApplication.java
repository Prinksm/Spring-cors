package com.argusoft.spring_cors;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.argusoft.spring_cors.car.Car;
import com.argusoft.spring_cors.config.AppConfig;

@SpringBootApplication
public class SpringCorsApplication {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        Car car = context.getBean(Car.class);
        car.turnOn();
        car.rotateWheel("frontLeft");
        car.applyBreak();
        car.applyClutch();
        car.turnOff();
	}

}
