public class ChaosRune {

    int id;
    String name;
    RuneElement element;
    double energyLevel;
    RuneCore core;

    public ChaosRune(int id, String name,
                     RuneElement element, double energyLevel) {
        this.id = id;
        this.name = name;
        this.element = element;
        this.energyLevel = energyLevel;
    }

    @Override
    public String toString() {
        return "ID: " + id
                + ", Name: " + name
                + ", Element: " + element
                + ", Energy: " + energyLevel;
    }
}