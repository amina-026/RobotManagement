package az.itbrains;


public class MedicalRobot extends Robot {
    String medicalTask;

    public MedicalRobot(String name, String model, int batteryLevel, boolean isActive, String medicalTask) {
        super(name, model, batteryLevel, isActive);
        this.medicalTask = medicalTask;
    }

    public void helpPatient() {
        System.out.println(this.name + " is helping patient");
        System.out.println("Medical task: " + this.medicalTask);
        super.useBattery(20);
    }
}