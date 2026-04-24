package Classs;

import Interfaces.IEngine;

public class GasoEngine implements IEngine {
    private int internalSpeed = 0;
    @Override
    public void increase() {
        internalSpeed++;
        System.out.println("  [GasoEngine] Internal speed increased to: " + internalSpeed + " km/h");
    }

    @Override
    public void decrease() {
        if(internalSpeed > 0){
            internalSpeed--;
        }
        System.out.println("  [GasoEngine] Internal speed decreased to: " + internalSpeed + " km/h");
    }

    @Override
    public void UpdatedSpeed(int carSpeed) {
        System.out.println("  [GasoEngine] Notified of car speed: " + carSpeed + " km/h");
        internalSpeed =carSpeed;
    }

    @Override
    public String getType() {
        return "Gaso Engine";    
    }
    public int getInternalSpeed(){
        return internalSpeed;
    }
    
}
