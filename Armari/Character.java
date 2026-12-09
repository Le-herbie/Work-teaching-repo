public class Character {     private String name;     private int level;     private int maxhealth;
   public Character(String name, int level, int maxhealth) {         this.name = name;         this.level = level;         this.maxhealth = maxhealth;     }
   public Character() {         this("Liam", 10, 100);     }
   public void Liam() {
        System.out.println(“Name:”);         System.out.println(name);
        System.out.println(“level:”);         System.out.println(level);
        System.out.println(“Health”);         System.out.println(maxhealth);     } }
