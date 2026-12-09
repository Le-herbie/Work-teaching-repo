public class Hero {
    private String heroclass;
    private int gold;
    private String equippedweapon;
    private String name;
    private int level;
    private int maxhealth;

    
    public Hero(String name, int level, int maxhealth, String heroclass, int gold, String equippedweapon) {
        this.name = name;
        this.level = level;
        this.maxhealth = maxhealth;
        this.heroclass = heroclass;
        this.gold = gold;
        this.equippedweapon = equippedweapon;
    }
    public Hero() {
        this("Liam2", 1, 100, "Ranger", 50, “Rusty Dagger”);
    }
    public void Liam2() {
        System.out.println(“Name:”);
        System.out.println(name);
        System.out.println(“level”);
        System.out.println(level);
        System.out.println(“Class:”);
        System.out.println(heroclass);
        System.out.println(“Health:”);
        System.out.println(maxhealth);
        System.out.println(“Weapon:”);
        System.out.println(equippedweapon);
    }
}
