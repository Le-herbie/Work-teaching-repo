public class Gamelauncher {
    public static void main(String[] args) {
        // 1. Created weapons
        Weapon flameSword = new Weapon("Flame Sword", 35, "Fire");
        Weapon woodenBow = new Weapon("Wooden Bow", 12); 
        // Uses 2arg constructor ("Physical")
        // 2. Created three heroes using all three constructors
        Hero customHero = new Hero("Liam", 23, 250, "Fighter", 1200, flameSword);
        Hero starterHero = new Hero("Link", "Startre Hero");
        Hero clonedHero = new Hero(customHero);
        // 3. Printed out all three hero sheets
        System.out.println("Custom Hero");
        customHero.printCharacterSheet();
        System.out.println("Starter Hero");
        starterHero.printCharacterSheet();
        System.out.println("Cloned Hero");
        clonedHero.printCharacterSheet();
        // Verified basic weapon info
        System.out.println( woodenBow.getInfo());
    }
}
