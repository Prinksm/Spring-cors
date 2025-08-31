package com.argusoft.spring_cors.car;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton")
public class Engine {
    public void start(){
        System.out.println("Engine is started");
    }
    public void stop(){
        System.out.println("Engine is stopped");
    }
}
