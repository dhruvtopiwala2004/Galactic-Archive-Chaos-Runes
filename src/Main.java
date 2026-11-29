public class Main {

    public static void main(String[] args) {

        final int CAPACITY = 5;

        ChaosRune[] runes = new ChaosRune[CAPACITY];

        runes[0] = new ChaosRune(
                101, "Flame Rune", RuneElement.FIRE, 95.75);

        runes[1] = new ChaosRune(
                102, "Mystic Rune", RuneElement.ARCANE, 87.45);

        runes[2] = new ChaosRune(
                103, "Shadow Rune", RuneElement.VOID, 76.89);

        System.out.println("Galactic Archive of Forbidden Spells");
        System.out.println("Phase 2: High-Precision Energy");

        System.out.println("Slot 0: " + runes[0]);
        System.out.println("Slot 1: " + runes[1]);
        System.out.println("Slot 2: " + runes[2]);
        System.out.println("Slot 3: " + runes[3]);
        System.out.println("Slot 4: " + runes[4]);

        // Testing narrowing cast
        int trucatedEnergy = (int) runes[0].energyLevel;

        System.out.println("\nEnergy Conversion Test");
        System.out.println("Original Energy: " + runes[0].energyLevel);
        System.out.println("Truncated Energy: " + trucatedEnergy);
    }
}