package src.test;
import java.util.Scanner;
import src.model.TowerPlay;

public class TowerOfHanoi {

    public static void main(String[] args) {
        // Setup
        TowerPlay towerPlay = new TowerPlay();

        towerPlay.stackPush(5);
        towerPlay.stackPushTwo(5);
        towerPlay.stackPushThree(5);
        towerPlay.stackPush(4);
        towerPlay.stackPush(3);
        towerPlay.stackPush(2);
        towerPlay.stackPush(1);

        Scanner scanner = new Scanner(System.in);


        // Display setup
        System.out.println("Welcome to Tower of Hanoi! \n" +
            "The goal of the game is to move the stack from the left side to the right. \n" + 
            "You can only move smaller rings onto larger ones or blank stacks. \n" + 
            "Signal your move with '# #', being the original stack and the stack being moved to. \n" + 
            "You can also say 'Quit' to quit.");

        System.out.println(
            "   -| |-        | |         | |    \n" +
            "  --| |--       | |         | |    \n" +
            " ---| |---      | |         | |    \n" +
            "----| |----     | |         | |    \n" +
            "-----------------------------------");
        

        // The game starts
        while(towerPlay.wincon < 4) {
            System.out.print("Move (from to): ");
            towerPlay.scan(scanner);

            // Quit check
            if(towerPlay.move.equals("Quit")) {
                towerPlay.QuitChange();
                break;
            }

            towerPlay.format();
            towerPlay.display();
        }

        // Finish text
        towerPlay.Quit();
        scanner.close();

    }
}