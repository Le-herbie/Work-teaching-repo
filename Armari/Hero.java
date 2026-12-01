public class Hero extends Character {
    private String heroClass;
    private int gold;
    private Weapon equippedWeapon;
    // Full Constructor
    public Hero(String name, int level, int maxHealth, String heroClass, int gold, Weapon equippedWeapon) {
        super(name, level, maxHealth);
        this.heroClass = heroClass;
        this.gold = gold;
        this.equippedWeapon = equippedWeapon;
    }
    // Starter Hero Constructor chaining to the full constructor
    public Hero(String name, String heroClass) {
        this(name, 1, 100, heroClass, 50, new Weapon());
    }
    // Copy Constructor creating a deep copy of the Hero and their Weapon
    public Hero(Hero other) {
        this(
            other.getName(),
            other.getLevel(),
            other.getMaxHealth(),
            other.heroClass,
            other.gold,
            new Weapon(other.equippedWeapon)
        );
    }
    public void printCharacterSheet() {
        System.out.println("Name:     " + getName() + " (Level " + getLevel() + " " + heroClass +")");
        System.out.println("Health:   " + getMaxHealth() + " HP");
        System.out.println("Gold:     " + gold + "g");
        System.out.println("Equipped: " + equippedWeapon.getInfo());
    }
}
