public class ChaosRune {

    int id;
    String name;
    RuneElement element;

    public ChaosRune(int id, String name, RuneElement element) {
        this.id = id;
        this.name = name;
        this.element = element;
    }

    @Override
    public String toString() {
        return "ID: " + id
                + ", Name: " + name
                + ", Element: " + element;
    }
}