package com.argusoft.spring_cors.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class SparkIgnite {
    @Before("execution(* com.argusoft..CarImpl.turnOn(..))")
    public void igniteSpark(){
        System.out.println("Spark is ignited");
    }
}
