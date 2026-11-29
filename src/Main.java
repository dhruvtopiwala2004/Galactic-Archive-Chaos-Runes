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

        // Phase 1: Roster setup
        System.out.println("\nRoster Setup Test");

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

        // Phase 3: Shared core references
        RuneCore sharedCore = new RuneCore("Aether Well");

        runes[0].core = sharedCore;
        runes[1].core = sharedCore;

        System.out.println("\nShared Core Test");
        System.out.println("Rune 1 Core: " + runes[0].core.powerSource);
        System.out.println("Rune 2 Core: " + runes[1].core.powerSource);

        runes[0].core.powerSource = "Void Rift";

        System.out.println("\nAfter Changing Rune 1 Core:");
        System.out.println("Rune 1 Core: " + runes[0].core.powerSource);
        System.out.println("Rune 2 Core: " + runes[1].core.powerSource);

        // Phase 4: Array traversal and null safety
        System.out.println("\nFinal Archive Roster");

        for (int i = 0; i < runes.length; i++) {

            System.out.println("\nSlot [" + i + "]");

            if (runes[i] != null) {

                System.out.println("ID: " + runes[i].id);
                System.out.println("Name: " + runes[i].name);
                System.out.println("Element: " + runes[i].element);
                System.out.println("Truncated Energy: "
                        + (int) runes[i].energyLevel);

                if (runes[i].core != null) {
                    System.out.println("Core Power Source: "
                            + runes[i].core.powerSource);
                } else {
                    System.out.println("Core Power Source: Not assigned");
                }

            } else {
                System.out.println("Slot [" + i
                        + "] is empty / phased out");
            }
        }
    }
}