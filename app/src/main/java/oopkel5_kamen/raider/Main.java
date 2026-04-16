package oopkel5_kamen.raider;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {
            MedalRepository<CoreMedal> repo = new MedalRepository<>();

            // HEAD
            repo.add(new CoreMedal(1, "Taka", SlotType.HEAD));
            repo.add(new CoreMedal(2, "Kuwagata", SlotType.HEAD));
            repo.add(new CoreMedal(3, "Lion", SlotType.HEAD));
            repo.add(new CoreMedal(4, "Sai", SlotType.HEAD));
            repo.add(new CoreMedal(5, "Shachi", SlotType.HEAD));
            repo.add(new CoreMedal(6, "Ptera", SlotType.HEAD));
            repo.add(new CoreMedal(7, "Cobra", SlotType.HEAD));

            // ARMS
            repo.add(new CoreMedal(8, "Tora", SlotType.ARMS));
            repo.add(new CoreMedal(9, "Kamakiri", SlotType.ARMS));
            repo.add(new CoreMedal(10, "Gorilla", SlotType.ARMS));
            repo.add(new CoreMedal(11, "Unagi", SlotType.ARMS));
            repo.add(new CoreMedal(12, "Kujaku", SlotType.ARMS));
            repo.add(new CoreMedal(13, "Tricera", SlotType.ARMS));
            repo.add(new CoreMedal(14, "Kame", SlotType.ARMS));

            // LEGS
            repo.add(new CoreMedal(15, "Batta", SlotType.LEGS));
            repo.add(new CoreMedal(16, "Cheetah", SlotType.LEGS));
            repo.add(new CoreMedal(17, "Zou", SlotType.LEGS));
            repo.add(new CoreMedal(18, "Tako", SlotType.LEGS));
            repo.add(new CoreMedal(19, "Condor", SlotType.LEGS));
            repo.add(new CoreMedal(20, "Tyranno", SlotType.LEGS));
            repo.add(new CoreMedal(21, "Wani", SlotType.LEGS));

            OOODriver driver = new OOODriver();
            TransformationEngine engine = new TransformationEngine();
            OScanner scanner = new OScanner();

            engine.addRule(new ComboRule("Tatoba", "Taka", "Tora", "Batta"));
            engine.addRule(new ComboRule("Gatakiriba", "Kuwagata", "Kamakiri", "Batta"));
            engine.addRule(new ComboRule("Latorartar", "Lion", "Tora", "Cheetah"));
            engine.addRule(new ComboRule("Sagohzo", "Sai", "Gorilla", "Zou"));
            engine.addRule(new ComboRule("Shauta", "Shachi", "Unagi", "Tako"));
            engine.addRule(new ComboRule("Tajadol", "Taka", "Kujaku", "Condor"));
            engine.addRule(new ComboRule("Putotyra", "Ptera", "Tricera", "Tyranno"));
            engine.addRule(new ComboRule("Burakawani", "Cobra", "Kame", "Wani"));

            while (true) {
                System.out.println("\n=== OOO DRIVER SIMULATOR ===");
                System.out.println("1. Insert Medal");
                System.out.println("2. Scan");
                System.out.println("3. Exit");
                System.out.print("Choose: ");

                int choice = input.nextInt();

                switch (choice) {

                    case 1 -> {
                        System.out.println("\nAvailable Medals:");
                        for (CoreMedal m : repo.getAll()) {
                            System.out.println(m.getId() + ". " + m.getName() + " (" + m.getType() + ")");
                        }

                        System.out.print("Enter medal ID: ");
                        int id = input.nextInt();

                        CoreMedal selected = null;

                        for (CoreMedal m : repo.getAll()) {
                            if (m.getId() == id) {
                                selected = m;
                                break;
                            }
                        }

                        if (selected != null) {
                            driver.insertMedal(selected);
                            System.out.println("Inserted: " + selected.getName());
                        } else {
                            System.out.println("Invalid ID!");
                        }
                    }

                    case 2 -> {
                        scanner.scan(driver, engine);
                    }

                    case 3 -> {
                        System.out.println("Exit");
                        return;
                    }

                    default -> System.out.println("Invalid choice!");
                }
            }
        }
    }
}