public class Weapon {
    private String name;
    private int damage;
    private String element;
    // Full constructor
    public Weapon(String name, int damage, String element) {
        this.name = name;
        this.damage = damage;
        this.element = element;
    }
    // 2 argument constructor chaining to the full constructor
    public Weapon(String name, int damage) {
        this(name, damage, "Physical");
    }
    // Default constructor chaining to the 2 argument constructor
    public Weapon() {
        this("Rusty Dagger", 5);
    }
    // Copy constructor helper to ensure a copy of the weapon
public Weapon(Weapon other) {
        this(other.name, other.damage, other.element);
    }
    public String getInfo() {
        return name + " (" + damage + " " + element + " DMG)";
    }
}
