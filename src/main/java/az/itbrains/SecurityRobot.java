package az.itbrains;


public class SecurityRobot extends Robot {
    boolean alarmEnabled;

    public SecurityRobot(String name, String model, int batteryLevel, boolean isActive, boolean alarmEnabled) {
        super(name, model, batteryLevel, isActive);
        this.alarmEnabled = alarmEnabled;
    }

    public void patrol() {
        System.out.println(this.name + " is patrolling");
        System.out.println("Alarm: " + this.alarmEnabled);
        super.useBattery(15);
    }
}
