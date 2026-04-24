package Classs;

import Interfaces.IEngine;

public class MixedHybridEngine  implements IEngine{
    private final GasoEngine GasoEngine;
    private final ElectronicEngine ElectronicEngine;
    private String ActiveEngine = "electric";
    public MixedHybridEngine() {
        this.GasoEngine = new GasoEngine();
        this.ElectronicEngine = new ElectronicEngine();
    }    

    @Override
    public void increase() {
        if("electric".equals(ActiveEngine)){
            ElectronicEngine.increase();
        }else{
            GasoEngine.increase();
        }
    }

    @Override
    public void decrease() {
        if("electric".equals(ActiveEngine)){
            ElectronicEngine.decrease();
        }else{
            GasoEngine.decrease();
        }
    }

    @Override
    public void UpdatedSpeed(int carSpeed) {
        System.out.println("  [MixedHybridEngine] Car speed is " + carSpeed + " km/h — selecting engine...");

        if(carSpeed <50){
            if(!"electric".equals(ActiveEngine)){
                System.out.println("  [MixedHybridEngine] Switching to ElectronicEngine (speed < 50)");
                ActiveEngine = "electric";
            }
            ElectronicEngine.UpdatedSpeed(carSpeed);
            
        } else {
            if(!"gas".equals(ActiveEngine)){
                System.out.println("[MixedHybridEngine] Switching to GasolineEngine (speed >= 50)");
                ActiveEngine = "gas";
            }
            GasoEngine.UpdatedSpeed(carSpeed);
        }
    }

    @Override
    public String getType() {
        return "Mixed Hybrid Engine";
    }
    public String getActiveEngine() {
        return ActiveEngine;
    }
    
}
