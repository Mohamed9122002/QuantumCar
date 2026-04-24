package Classs;

import Interfaces.IEngine;

public class CarFactory {
    // Create new Car 
    public static Car createCar(String engineType) {
        IEngine engine = buildEngine(engineType);
        System.out.println("[CarFactory] Creating car with: " + engine.getType());
        return new Car(engine);
    }
    // Replace engine of existing Car
    public static void replaceEngine(Car car, String engineType) {
        IEngine newEngine = buildEngine(engineType);
        System.out.println("[CarFactory] Replacing engine: " + newEngine.getType());
        car.setEngine(newEngine);
    }
    private static IEngine buildEngine(String engineType) {
        return switch (engineType.toLowerCase()) {
            case "gas"      -> new GasoEngine();
            case "electric" -> new ElectronicEngine();
            case "hybrid"   -> new MixedHybridEngine();
            default -> throw new IllegalArgumentException(
                "[CarFactory] Unknown engine type: \"" + engineType + "\". Use gas | electric | hybrid");
        };
    }
}
