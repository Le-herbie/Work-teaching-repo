public class Character {
    private String name;
    private int level;
    private int maxHealth;
    //  the full constructor
    public Character(String name, int level, int maxHealth) {
        this.name = name;
        this.level = level;
        this.maxHealth = maxHealth;
    }
    // 1 argument constructor chaining to the full constructor
    public Character(String name) {
        this(name, 1, 100);
    }
    public String getName() {
        return name;
    }
    public int getLevel() {
        return level;
    }
    public int getMaxHealth() {
        return maxHealth;
    }
}
