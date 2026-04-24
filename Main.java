import Classs.Car;
import Classs.CarFactory;

public class Main {
    public static void main(String[] args) {
        System.out.println("\n*************************************");
        System.out.printf ("Gaso Car");
        System.out.println("\n***************************************");
        Car gasCar = CarFactory.createCar("gas");
        gasCar.Start();
        gasCar.Accelerate();   // 20
        gasCar.Accelerate();   // 40
        gasCar.Accelerate();   // 60
        gasCar.Brake();        // 40
        gasCar.Brake();        // 20
        gasCar.Brake();        // 0 
        gasCar.Stop();
        System.out.println("\n*************************************");
        System.out.printf ("\nelectricCar");
        System.out.println("\n***************************************");
        Car electricCar = CarFactory.createCar("electric");
        electricCar.Start();
        electricCar.Accelerate();  // 20
        electricCar.Accelerate();  // 40
        electricCar.Brake();       // 20
        electricCar.Brake();       // 0
        electricCar.Stop();
        System.out.println("\n*************************************");
        System.out.printf ("\nhybridCar");
        System.out.println("\n***************************************");
        Car hybridCar = CarFactory.createCar("hybrid");
        hybridCar.Start();
        hybridCar.Accelerate();  // 20
        hybridCar.Accelerate();  // 40
        hybridCar.Accelerate();  // 60 swithc to Gas 
        hybridCar.Accelerate();  // 80
        hybridCar.Brake();       // 60
        hybridCar.Accelerate();  // 40 swithc to electric
        hybridCar.Brake();       // 20 electric
        hybridCar.Brake();       //0
        hybridCar.Stop();
        System.out.println("\n*************************************");
        System.out.printf (" nStop without braking first");
        System.out.println("\n***************************************");
        Car testCar = CarFactory.createCar("gas");
        testCar.Start();
        testCar.Accelerate();  // 20
        testCar.Stop();        // ← should refuse (speed != 0)
        testCar.Brake();       // back to 0
        testCar.Stop();
        System.out.println("\n*************************************");
        System.out.printf (" \nAccelerate beyond 200 km/h");
        System.out.println("\n***************************************");
        Car fastCar = CarFactory.createCar("electric");
        fastCar.Start();
        for (int i = 0; i < 12; i++) fastCar.Accelerate();  // tries to go beyond 200
        System.out.println("Final speed: " + fastCar.GetSpeed() + " km/h (max is 200)");
        // bring back to 0
        for (int i = 0; i < 12; i++) fastCar.Brake();
        fastCar.Stop();
        System.out.println("\n*************************************");
        System.out.printf (" \n Engine Replacement via Factory");
        System.out.println("\n ***************************************");
        Car myCar = CarFactory.createCar("gas");
        myCar.Start();
        myCar.Accelerate();   // 20
        myCar.Brake();        // 0
        myCar.Stop();
        // Now swap to hybrid
        CarFactory.replaceEngine(myCar, "hybrid");
        myCar.Start();
        myCar.Accelerate();   // 20 → Electric
        myCar.Accelerate();   // 40 → Electric
        myCar.Accelerate();   // 60 → Gas
        myCar.Brake();        // 40
        myCar.Brake();        // 20
        myCar.Brake();        // 0
        myCar.Stop();
        System.out.println("\n*************************************");
        System.out.printf (" \nReplace engine while running");
        System.out.println("\n***************************************");
        Car runningCar = CarFactory.createCar("gas");
        runningCar.Start();
        runningCar.Accelerate();
        CarFactory.replaceEngine(runningCar, "electric");  // should refuse
        runningCar.Brake();
        runningCar.Stop();
    }
}