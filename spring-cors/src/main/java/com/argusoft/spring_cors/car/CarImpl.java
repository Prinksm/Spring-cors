package com.argusoft.spring_cors.car;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class CarImpl implements Car {

    @Autowired
    public Engine engine;
    private final Wheels frontLeftWheel;    
    private final Wheels frontRightWheel;   
    private final Wheels rearLeftWheel;    
    private final Wheels rearRightWheel;

    public CarImpl(Wheels frontLeftWheel, Wheels frontRightWheel, Wheels rearLeftWheel, Wheels rearRightWheel) {        
        this.frontLeftWheel = frontLeftWheel;        
        this.frontRightWheel = frontRightWheel;        
        this.rearLeftWheel = rearLeftWheel;        
        this.rearRightWheel = rearRightWheel;   
     }

    @Override
    public void turnOn() {
        System.out.println("Car is turned on");
        engine.start();
    }

    @Override
    public void applyBreak() {
       System.out.println("Break is applied");
    }

    @Override
    public void applyClutch() {
       System.out.println("Clutch is applied");
    }

    @Override
    public void turnOff() {
       System.out.println("Car is turned off");
       engine.stop();
    }
    @Override
    public void rotateAllWheels() {
        frontLeftWheel.rotate();
        frontRightWheel.rotate();
        rearLeftWheel.rotate();
        rearRightWheel.rotate();
    }

    @Override
    public void rotateWheel(String wheelName) {
        if ("frontLeft".equals(wheelName)) {
            frontLeftWheel.rotate();
        } else if ("frontRight".equals(wheelName)) {
            frontRightWheel.rotate();
        } else if ("rearLeft".equals(wheelName)) {
            rearLeftWheel.rotate();
        } else if ("rearRight".equals(wheelName)) {
            rearRightWheel.rotate();
        } else {
            System.out.println("Invalid wheel name: " + wheelName);
        }
    }

}
