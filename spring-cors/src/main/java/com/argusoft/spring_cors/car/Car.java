package com.argusoft.spring_cors.car;

public interface Car {
    public void turnOn();
    public void applyBreak(); 
    public void applyClutch();
    public void turnOff();
    public void rotateAllWheels();
    public void rotateWheel(String wheelName);
}
