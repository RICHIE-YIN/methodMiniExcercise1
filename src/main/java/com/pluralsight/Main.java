package com.pluralsight;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    //1
    public static void printWelcome() {
        System.out.println("Welcome to Code Quest!");
    }

    //2
    public static void displayPlayerName(String playerName){
        System.out.println("Player joined: " + playerName);
    }

    //3
    public static void showLevel(int level){
        System.out.println("Level: " + level);
    }

    //4
    public static void attack(String attacker, String target){
        System.out.println(attacker + " attacks " + target +"!");
    }

    //5
    public static void foundItem(String player, String item){
        System.out.println(player + " found a" + item + "!");
    }

    //6
    public static void castSpell(String wizard, String spellName, int manaCost){
        System.out.println(wizard + " casts " + spellName + " costing" + manaCost + "mana!");
    }

    //7
    public static void gameOver(String player){
        System.out.println("GAME OVER for [player]!");
    }

    //8
    public static void displayInventory(String player, int itemCount){
        System.out.println(player + " has " + itemCount + " items in inventory.");
    }

    //9
    public static void enterDungeon(String player, String dungeonName){
        System.out.println(player + " bravely enters the " + dungeonName + ".");
    }

    //10
    public static void victoryDance(String player){
        System.out.println(player + " does a little victory dance!");
    }

    public static void main(String[] args) {
//        https://github.com/BrightBoost/learningjava/blob/main/exercises/methodMiniExercises1.md
        //1
        printWelcome();

        //2
        displayPlayerName("Richie");

        //3
        showLevel((15));

        //4
        attack("Richie", "Rich");

        //5
        foundItem("Richie", "Money");

        //6
        castSpell("Richie","Super rich", 24);

        //7
        gameOver("Richie");

        //8
        displayInventory("Richie", 24);

        //9
        enterDungeon("Richie", "Richland");

        //10
        victoryDance("Richie");

        //11
    }
}
