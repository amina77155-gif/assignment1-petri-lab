
public class PetriTests {

    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {

        Microbe m = new Microbe("Bob", "E.coli", 50, 1.0);

        // Normal cases
        check("Normal constructor", m.getEnergy() == 50);
        check("Eating food", m.eat(20) && m.getEnergy() == 70);
        check("Metabolism", m.metabolism() == 3);
        check("Valid name change", m.setName("Alice") &&
                m.getName().equals("Alice"));

        // Boundary cases
        Microbe zero = new Microbe("Zero", "E.coli", 0, 0.5);
        check("Zero energy is valid", zero.getEnergy() == 0 && zero.isAlive());

        Microbe full = new Microbe("Full", "E.coli", 100, 1.0);
        check("Energy cannot exceed 100",
                full.eat(100) && full.getEnergy() == 100);

        check("Minimum size is valid", zero.setSize(0.5));
        check("Maximum size is valid", zero.setSize(10.0));

        // Invalid cases
        Microbe invalid = new Microbe("", "", 500, -3);
        check("Invalid constructor values",
                invalid.getName().equals("microbe") &&
                        invalid.getSpecies().equals("unknown") &&
                        invalid.getEnergy() == 50 &&
                        invalid.getSize() == 1.0);

        check("Blank name rejected", !m.setName(" "));
        check("Invalid size rejected", !m.setSize(11.0));
        check("NaN size rejected", !m.setSize(Double.NaN));
        check("Negative food rejected", !m.eat(-5));

        // Division
        Microbe parent = new Microbe("Parent", "E.coli", 100, 1.0);
        Microbe daughter = parent.divide();

        check("Division works",
                daughter != null &&
                        parent.getEnergy() == 50 &&
                        daughter.getEnergy() == 50 &&
                        daughter.getGeneration() == 2);

        // PetriDish tests
        PetriDish dish = new PetriDish("Test dish", 3);

        check("Add microbe", dish.add(parent));
        check("Null rejected", !dish.add(null));

        dish.add(new Microbe("Alice", "E.coli", 50, 1.0));
        dish.add(new Microbe("Tom", "Salmonella", 50, 1.0));

        check("Full dish rejected", !dish.add(new Microbe("Extra", "E.coli")));

        check("Invalid index rejected", dish.get(-1) == null);
        check("Correct count", dish.getCount() == 3);

        System.out.println("\n========== TEST RESULTS ==========");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}
