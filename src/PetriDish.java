
public class PetriDish {

    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;

    public PetriDish(String label, int capacity) {
        this.label = (label == null || label.isBlank()) ? "dish" : label;

        if (capacity < 1 || capacity > 100) {
            capacity = 10;
        }

        this.slots = new Microbe[capacity];
        this.count = 0;
        this.tickNumber = 0;
    }

    public String getLabel() {
        return label;
    }

    public int getCount() {
        return count;
    }

    public int getTickNumber() {
        return tickNumber;
    }

    public int getCapacity() {
        return slots.length;
    }

    public boolean add(Microbe m) {
        if (m == null || count >= slots.length) {
            return false;
        }

        slots[count] = m;
        count++;

        return true;
    }

    public Microbe get(int index) {
        if (index < 0 || index >= count) {
            return null;
        }

        return slots[index];
    }

    public void feedAll(int portion) {
        for (int i = 0; i < count; i++) {
            slots[i].eat(portion);
        }
    }

    public int tick() {
        tickNumber++;

        int before = count;

        for (int i = 0; i < before; i++) {
            slots[i].live();
        }

        int daughtersAdded = 0;

        for (int i = 0; i < before; i++) {
            Microbe daughter = slots[i].divide();

            if (daughter != null && add(daughter)) {
                daughtersAdded++;
            }
        }

        return daughtersAdded;
    }

    public int countAlive() {
        int aliveCount = 0;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                aliveCount++;
            }
        }

        return aliveCount;
    }

    public Microbe strongest() {
        Microbe strongest = null;

        for (int i = 0; i < count; i++) {
            Microbe current = slots[i];

            if (current.isAlive()) {
                if (strongest == null ||
                        current.getEnergy() > strongest.getEnergy()) {
                    strongest = current;
                }
            }
        }

        return strongest;
    }

    public double averageEnergy() {
        int totalEnergy = 0;
        int aliveCount = 0;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                totalEnergy += slots[i].getEnergy();
                aliveCount++;
            }
        }

        if (aliveCount == 0) {
            return 0.0;
        }

        return (double) totalEnergy / aliveCount;
    }

    public int removeDead() {
        int oldCount = count;
        int newCount = 0;

        for (int i = 0; i < oldCount; i++) {
            if (slots[i].isAlive()) {
                slots[newCount] = slots[i];
                newCount++;
            }
        }

        int removed = oldCount - newCount;

        for (int i = newCount; i < oldCount; i++) {
            slots[i] = null;
        }

        count = newCount;

        return removed;
    }

    public void printReport() {
        System.out.println(
                "--- " + label +
                        " | tick " + tickNumber +
                        " | alive " + countAlive() +
                        " | count " + count +
                        " | capacity " + slots.length + " ---"
        );

        for (int i = 0; i < count; i++) {
            System.out.println(slots[i]);
        }
    }

    @Override
    public String toString() {
        return String.format(
                "%s: %d/%d microbes, %d alive, avg energy %.1f",
                label,
                count,
                slots.length,
                countAlive(),
                averageEnergy()
        );
    }
}
