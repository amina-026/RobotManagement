package az.itbrains;


public class CleaningRobot extends Robot {
    String cleaningType;

    public CleaningRobot(String name, String model, int batteryLevel, boolean isActive, String cleaningType) {
        super(name, model, batteryLevel, isActive);
        this.cleaningType = cleaningType;
    }

    public void clean() {
        System.out.println(this.name + " is cleaning");
        System.out.println("Cleaning type: " + this.cleaningType);
        super.useBattery(10);
    }
}

