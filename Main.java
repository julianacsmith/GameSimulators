import java.util.*;

public class Main {
    public static void main (String[] args){
        runIntro();
    }

    public static void runIntro(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Well good day to you, new Games Master! It's a pleasure to finally make your acquantance!");
        pause(2500);
        System.out.println("You may call me The Game. It is always a pleasure to see new faces and aid them in their...chaotic...endeavors >:)");
        pause(2500);
        System.out.println("Below is the list of all the games available for you to run. They may have their individual personalization questions later.");
        System.out.println("1 - Hunger Games (up to 24 participants)\n~ More Options Coming Soon! ~");

        System.out.print("Please select your game of choice by entering it's corresponding number or enter -1 to exit >> ");
        int gameSelection = scanner.nextInt();

        switch(gameSelection){
            case 1:
                runHungerGames();
                break;
            default:
                runExit();
                break;
        }
    }

    public static void runHungerGames(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Excellent choice! I shall prepare the arena!");
        pause(5000);

        System.out.println("=-=-=-=-=-=-=-=-=- <> -=-=-=-=-=-=-=-=-=\n");
        System.out.println("Welcome to the Hunger Games! May the odds be ever in our contestants favors!\n");
        System.out.println("I shall explain how things work here in Panem so we once again celebrate the Hunger Games!\n");

        System.out.println("First I'll ask about the level of complexity you wish to run! Below are the levels offered:");
        System.out.println("1 - Name and District. You basic Hunger Games simulator!");
        System.out.println("2 - Add weapons! Integrates weapon preferences for each character!");
        System.out.println("3 - Strengths and Weaknesses. Adds the extra elements of randomized dice rolls for combat encounters, adding a bit of strategy to the mix!");
        System.out.print("Please select your desired level >> ");

        int lvl = scanner.nextInt();

        System.out.println("Fantastic choice!\nThis game can support up to 24 contestants, though you don't have to fill each slot. Simply type \"Done\" whenever you're finished and I'll commence the games!");

        switch (lvl) {
            case 1:
                System.out.println("You've selected lvl 1. When prompted, simple enter each contestant's name and district.");
                break;
            case 2:
                System.out.println("You've selected lvl 2. When prompted, simple enter each contestant's name, district, and weapon.");
                break;
            default:
                System.out.println("You've selected lvl 3. When prompted, simple enter each contestant's name, district, weapon, strength, and weakness.");
                break;
        }

        System.out.println("You may edit any contestant and any point during this process by typing \"Edit\"");
    }

    public static void runExit(){
        System.out.println("It's unfortunate that we must part ways so soon!\nI look forward to our next adventure!");
    }

    public static void pause(int sec){
        try {
            Thread.sleep(sec);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}