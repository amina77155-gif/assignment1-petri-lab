
public class Main {

    public static void main(String[] args) {

        PetriDish dish = new PetriDish("Dish A", 20);

        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input: " + invalid);

        Microbe m1 = new Microbe("Amina", "E.coli", 100, 1.0);
        Microbe m2 = new Microbe("Bob", "E.coli", 100, 0.5);
        Microbe m3 = new Microbe("Alice", "Salmonella", 100, 1.5);
        Microbe m4 = new Microbe("Tom", "Salmonella", 100, 2.0);
        Microbe m5 = new Microbe("Tiny", "E.coli", 100, 10.0);

        dish.add(m1);
        dish.add(m2);
        dish.add(m3);
        dish.add(m4);
        dish.add(m5);

        dish.feedAll(10);

        for (int i = 1; i <= 8; i++) {

            System.out.println("\n========== TICK " + i + " ==========");

            int daughters = dish.tick();

            System.out.println("Daughters added: " + daughters);

            dish.printReport();

            int removed = dish.removeDead();

            System.out.println("Dead microbes removed: " + removed);
        }

        System.out.println("\n========== FINAL REPORT ==========");

        System.out.println(dish);

        Microbe strongest = dish.strongest();

        if (strongest != null) {
            System.out.println("Strongest microbe: " + strongest);
        } else {
            System.out.println("No living microbes.");
        }

        System.out.println("Average energy: " + dish.averageEnergy());
    }
}
