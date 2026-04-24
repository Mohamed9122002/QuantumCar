package Classs;

import Interfaces.IEngine;

public class Car {
    private static final int MainSpeed     = 0;
    private static final int SpeedStep    = 20;
    private static final int MaxSpeed     = 200;    
    private int Speed = 0;
    private boolean Running = false;
    private IEngine engine;

    public Car(IEngine engine) {
        this.engine = engine;
    }
    // Change engine (Factory replaces engine)
    public void setEngine(IEngine engine) {
        if (Running) {
            System.out.println("[Car] Cannot replace engine while the car is running. Please stop first.");
            return;
        }
        System.out.println("[Car] Engine replaced → " + engine.getType());
        this.engine = engine;
    }
    public IEngine GetEngine() {
        return engine;
    }
    // Car has Four  operations
    public void Start(){
        if (Running) {
            System.out.println("[Car] Already running.");
            return;
        }
        Speed  =0 ;
        Running = true;
        System.out.println("[Car] Started with " + engine.getType() + " — Speed: " + Speed + " km/h");
        engine.UpdatedSpeed(Speed);

    }
    public void Stop(){
        if (!Running) {
            System.out.println("[Car] Car is already stopped.");
            return;
        }
        if (Speed != 0) {
            System.out.println("[Car] Cannot stop — current speed is " + Speed + " km/h. Brake first!");
            return;
        }
        Running = false;
        System.out.println("[Car] Stopped successfully.");
    }
    public void Accelerate(){
        if (!Running) {
            System.out.println("[Car] Car is not running. Start it first!");
            return;
        }
        if (Speed>= MaxSpeed) {
            System.out.println("[Car] Already at maximum speed of " + MaxSpeed + " km/h.");
            return;            
        }
        Speed = Math.min(Speed+ SpeedStep,MaxSpeed);
        System.out.println("[Car] Accelerated → Speed: " + Speed + " km/h");
        engine.UpdatedSpeed(Speed);
    }
    public void Brake(){
        if (!Running) {
            System.out.println("[Car] Car is not running. Start it first!");
            return;
        }
        if (Speed <= MainSpeed) {
            System.out.println("[Car] Already at minimum speed of " + MainSpeed + " km/h.");
            return;            
        }
        Speed = Math.max(Speed - SpeedStep, MainSpeed);
        System.out.println("[Car] Braked → Speed: " + Speed + " km/h");
        engine.UpdatedSpeed(Speed);
    }
    public int GetSpeed() {
        return Speed;
    }
    public boolean IsRunning() {
        return Running;
    }
}
