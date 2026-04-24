package Classs;

import Interfaces.IEngine;

public class ElectronicEngine implements IEngine {
    private int internalSpeed = 0;
    @Override
    public void increase() {
        internalSpeed++;
        System.out.println("  [ElectronicEngine] Internal speed increased to: " + internalSpeed + " km/h");
    }
    @Override
    public void decrease() {
        if (internalSpeed > 0) {
            internalSpeed--;
        }
        System.out.println("  [ElectronicEngine] Internal speed decreased to: " + internalSpeed + " km/h");
    }
    @Override
    public void UpdatedSpeed(int carSpeed) {
        System.out.println("  [ElectronicEngine] Internal speed updated to: " + internalSpeed + " km/h");
        internalSpeed = carSpeed;
    }   
    

    @Override
    public String getType() {  
        return "Electronic Engine";
    }
    public int getInternalSpeed() {
        return internalSpeed;
    }
    
}
