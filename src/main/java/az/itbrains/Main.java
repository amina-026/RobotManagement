package az.itbrains;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Robot[] robots = {
                new CleaningRobot("CleanBot", "CL-101", 80, false, "Floor"),
                new SecurityRobot("GuardBot", "SC-201", 90, false, true),
                new MedicalRobot("MedBot", "MD-301", 20, false, "First Aid")
        };

        for (int i = 0; i < robots.length; i++) {
            robots[i].showInfo();
            System.out.println("     ");
        }

        System.out.println("Enter model:");
        String model = input.nextLine();

        for (int i = 0; i < robots.length; i++) {
            if (robots[i].model.equalsIgnoreCase(model)) {
                robots[i].showInfo();
            }
        }

        ArrayList<Robot> activeRobots = new ArrayList<>();

        for (int i = 0; i < robots.length; i++) {
            if (robots[i].isActive) {
                activeRobots.add(robots[i]);
            }
        }

        System.out.println("Low battery robots:");

        for (int i = 0; i < robots.length; i++) {
            if (robots[i].batteryLevel < 30) {
                robots[i].showInfo();
            }
        }

        try {
            System.out.println("Choose robot number:");

            for (int i = 0; i < robots.length; i++) {
                System.out.println(i + " - " + robots[i].name);
            }

            int choice = input.nextInt();

            if (choice < 0 || choice >= robots.length) {
                throw new Exception();
            }

            robots[choice].activate();
            activeRobots.clear();

            for (int i = 0; i < robots.length; i++) {
                if (robots[i].isActive) {
                    activeRobots.add(robots[i]);
                }
            }

            System.out.println("Robot activated!");

        } catch (Exception e) {
            System.out.println("Wrong input or robot not found!");
        }

        input.close();
    }
}