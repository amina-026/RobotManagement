package az.itbrains;

public class Robot {
    String name;
    String model;
    int batteryLevel;
    boolean isActive;

    public Robot(String name, String model, int batteryLevel, boolean isActive) {
        this.name = name;
        this.model = model;
        this.batteryLevel = batteryLevel;
        this.isActive = isActive;
    }

    public void showInfo() {
        System.out.println("Name: " + this.name);
        System.out.println("Model: " + this.model);
        System.out.println("Battery: " + this.batteryLevel);
        System.out.println("Active: " + this.isActive);
    }

    public void activate() {
        this.isActive = true;
    }

    public void showBattery() {
        System.out.println(this.batteryLevel);
    }

    public void chargeBattery(int amount) {
        this.batteryLevel += amount;
        if (this.batteryLevel > 100) {
            this.batteryLevel = 100;
        }
    }

    public void useBattery(int amount) {
        this.batteryLevel -= amount;
        if (this.batteryLevel < 0) {
            this.batteryLevel = 0;
        }
    }
}