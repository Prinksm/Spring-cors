package com.argusoft.spring_cors.car;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Wheels {
    private static int wheelCounter=1;
    private int wheelId;
   private final String name;

    public Wheels(String name) {
        this.wheelId = ++wheelCounter;
        this.name = name;
    }

    public void rotate() {
        System.out.println(name + " Wheel " + wheelId + " rotating!");
    }
}
