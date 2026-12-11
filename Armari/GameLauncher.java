public class GameLauncher {
    public static void main(String[] args) {
        System.out.println("Default Hero:");
        Character one = new Character();
        one.Liam();
        Weapon weapon = new Weapon();
        System.out.println(weapon.getinfo());
        System.out.println();
        System.out.println("Starter Hero:");
        Hero two = new Hero();
        two.Liam2();
System.out.println();
System.out.println("Copy of hero:");
two.Liam2();
System.out.println();
System.out.println("Weapons:");
System.out.println("(Flame Sword, 35, Fire)");
System.out.println("(Wooden Bow, 12)");

    }
}