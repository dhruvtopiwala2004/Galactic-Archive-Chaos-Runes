public class Main {

    public static void main(String[] args) {

        final int CAPACITY = 5;

        ChaosRune[] runes = new ChaosRune[CAPACITY];

        runes[0] = new ChaosRune(
                101, "Flame Rune", RuneElement.FIRE);

        runes[1] = new ChaosRune(
                102, "Mystic Rune", RuneElement.ARCANE);

        runes[2] = new ChaosRune(
                103, "Shadow Rune", RuneElement.VOID);

        System.out.println("Galactic Archive of Forbidden Spells");
        System.out.println("Phase 1: Roster Setup");

        System.out.println("Slot 0: " + runes[0]);
        System.out.println("Slot 1: " + runes[1]);
        System.out.println("Slot 2: " + runes[2]);
        System.out.println("Slot 3: " + runes[3]);
        System.out.println("Slot 4: " + runes[4]);
    }
}