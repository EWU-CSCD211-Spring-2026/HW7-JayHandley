package src.model;
import java.util.Scanner;
import java.util.Stack;

public class TowerPlay {

    // Setup
    public int inputFrom = 5;
    public int inputTo = 10;
    public int wincon = 0;
    public String move = "";
    public int format = 5;
    public int fromTop = 0;
    public int toTop = 0;
    public int Quit = 0;
    public int hold = 0;
    public char first = 0;
    public char second = 0;
    public char space = ' ';

    Scanner scanner = new Scanner(System.in);

    Stack<Integer> towerOne = new Stack<>();
    Stack<Integer> towerTwo = new Stack<>();
    Stack<Integer> towerThree = new Stack<>();


    //Pushes to a stack for setup
    public void stackPush(int number) {
        towerOne.push(number);
    }

    public void stackPushTwo(int number) {
        towerTwo.push(number);
    }

    public void stackPushThree(int number) {
        towerThree.push(number);
    }

    //
    public void scan(Scanner scanner) {
        move = scanner.nextLine();
        first = move.charAt(0);
        second = move.charAt(2);
        space = move.charAt(1);
    }

    //Changes the quit variable
    public void QuitChange() {
        Quit++;
    }

    //Checks for the correct format and if so, updates the stacks
    public void format() {
        if(move.length() == 3) {
            if(Character.isWhitespace(space)) {
                inputFrom = Integer.parseInt(String.valueOf(first));
                inputTo = Integer.parseInt(String.valueOf(second));
                if((inputFrom > 0) && (inputFrom < 4) && (inputTo > 0) && (inputTo < 4)) {
                    if(inputFrom == inputTo) {
                        format = 1;
                        } else {format = 0;}
                } else {format = 2;}
            } else {format = 3;}
        } else {format = 4;}

        // Error messages and moving the ring
        if(format == 0) {
            if(inputFrom == 1) {
                fromTop = towerOne.peek();
            } else if (inputFrom == 2) {
                fromTop = towerTwo.peek();
            } else {
                fromTop = towerThree.peek();
            }

            if(inputTo == 1) {
                toTop = towerOne.peek();
            } else if (inputTo == 2) {
                toTop = towerTwo.peek();
            } else {
                toTop = towerThree.peek();
            }

            if(fromTop == 5) {
                System.out.println("Illegal move. You cannot move from an empty stack.");
                System.out.print("Move (from to): ");
                scan(scanner);
                format();
            } else if(fromTop > toTop) {
                System.out.println("Illegal move. You cannot move a bigger ring onto a smaller one.");
                System.out.print("Move (from to): ");
                scan(scanner);
                format();
            } else {
                if(inputFrom == 1) {
                    towerOne.pop();
                } else if (inputFrom == 2) {
                    towerTwo.pop();
                } else {
                    towerThree.pop();
                }

                if(inputTo == 1) {
                    towerOne.push(fromTop);
                } else if (inputTo == 2) {
                    towerTwo.push(fromTop);
                } else {
                    towerThree.push(fromTop);
                }
            }

        } else if (format == 1) {
            System.out.println("Illegal move. You cannot move to the same stack.");
            System.out.print("Move (from to): ");
                scan(scanner);
                format();
        } else if (format == 2) {
            System.out.println("Illegal move. Make sure the numbers are between 1 and 3.");
            System.out.print("Move (from to): ");
                scan(scanner);
                format();
        } else if (format == 3) {
            System.out.println("Illegal move. Make sure you have a space in between your numbers.");
            System.out.print("Move (from to): ");
                scan(scanner);
                format();
        } else {
            System.out.println("Illegal move. Make sure you use the format '# #'");
            System.out.print("Move (from to): ");
                scan(scanner);
                format();
        }
    }





    //Print move 
    public void display() {
//Tower 1 size = 4
        if(towerOne.size() == 5) {
            System.out.print(
                "   -| |-        | |         | |    \n" +
                "  --| |--       | |         | |    \n" +
                " ---| |---      | |         | |    \n" +
                "----| |----     | |         | |    \n");
// Tower 1 size = 3
        } else if(towerOne.size() == 4) {
            System.out.println("    | |         | |         | |    ");
            if(towerTwo.size() == 2) {
                if(towerTwo.peek() == 1) {
                    System.out.print(
                "  --| |--       | |         | |    \n" +
                " ---| |---      | |         | |    \n" +
                "----| |----    -| |-        | |    \n");
                } else if(towerTwo.peek() == 2) {
                    System.out.print(
                "   -| |-        | |         | |    \n" +
                " ---| |---      | |         | |    \n" +
                "----| |----   --| |--       | |    \n");
                } else if(towerTwo.peek() == 3) {
                    System.out.print(
                "   -| |-        | |         | |    \n" +
                "  --| |--       | |         | |    \n" +
                "----| |----  ---| |---      | |    \n");
                } else if(towerTwo.peek() == 4) {
                    System.out.print(
                "   -| |-        | |         | |    \n" +
                "  --| |--       | |         | |    \n" +
                " ---| |---  ----| |----     | |    \n");
                }
            } else {
                if(towerThree.peek() == 1) {
                    System.out.print(
                "  --| |--       | |         | |    \n" +
                " ---| |---      | |         | |    \n" +
                "----| |----     | |        -| |-   \n");
                } else if(towerThree.peek() == 2) {
                    System.out.print(
                "   -| |-        | |         | |    \n" +
                " ---| |---      | |         | |    \n" +
                "----| |----     | |       --| |--  \n");
                } else if(towerThree.peek() == 3) {
                    System.out.print(
                "   -| |-        | |         | |    \n" +
                "  --| |--       | |         | |    \n" +
                "----| |----     | |      ---| |--- \n");
                } else if(towerThree.peek() == 4) {
                    System.out.print(
                "   -| |-        | |         | |    \n" +
                "  --| |--       | |         | |    \n" +
                " ---| |---      | |     ----| |----\n");
                }
            }
//Tower 1 size = 2
        } else if(towerOne.size() == 3) {
            System.out.println("    | |         | |         | |    \n" +
                               "    | |         | |         | |    ");
            if(towerTwo.size() == 3) {
                hold = towerOne.peek();
                towerOne.pop();
                if(towerOne.peek() == 4 && hold == 3) {
                    System.out.print(
                        " ---| |---     -| |-        | |    \n" +
                        "----| |----   --| |--       | |    \n");
                } else if(towerOne.peek() == 4 && hold == 2) {
                    System.out.print(
                        "  --| |--      -| |-        | |    \n" +
                        "----| |----  ---| |---      | |    \n");
                } else if(towerOne.peek() == 4 && hold == 1) {
                    System.out.print(
                        "   -| |-      --| |--       | |    \n" +
                        "----| |----  ---| |---      | |    \n");
                } else if(towerOne.peek() == 3 && hold == 2) {
                    System.out.print(
                        "  --| |--      -| |-        | |    \n" +
                        " ---| |---  ----| |----     | |    \n");
                } else if(towerOne.peek() == 3 && hold == 1) {
                    System.out.print(
                        "   -| |-      --| |--       | |    \n" +
                        " ---| |---  ----| |----     | |    \n");
                } else if(towerOne.peek() == 2 && hold == 1){
                    System.out.print(
                        "   -| |-     ---| |---      | |    \n" +
                        "  --| |--   ----| |----     | |    \n");
                } 
                towerOne.push(hold);
            } else if(towerTwo.size() == 2) {
                if(towerTwo.peek() == 1 && towerThree.peek() == 2) {
                    System.out.print(
                        " ---| |---      | |         | |    \n" +
                        "----| |----    -| |-      --| |--  \n");
                } else if(towerTwo.peek() == 1 && towerThree.peek() == 3) {
                    System.out.print(
                        "  --| |--       | |         | |    \n" +
                        "----| |----    -| |-     ---| |--- \n");
                } else if(towerTwo.peek() == 1 && towerThree.peek() == 4) {
                    System.out.print(
                        "  --| |--       | |         | |    \n" +
                        " ---| |---     -| |-    ----| |----\n");
                } else if(towerTwo.peek() == 2 && towerThree.peek() == 1) {
                    System.out.print(
                        " ---| |---      | |         | |    \n" +
                        "----| |----   --| |--      -| |-   \n");
                } else if(towerTwo.peek() == 2 && towerThree.peek() == 3) {
                    System.out.print(
                        "   -| |-        | |         | |    \n" +
                        "----| |----   --| |--    ---| |--- \n");
                } else if(towerTwo.peek() == 2 && towerThree.peek() == 4) {
                    System.out.print(
                        "   -| |-        | |         | |    \n" +
                        " ---| |---    --| |--   ----| |----\n");
                } else if(towerTwo.peek() == 3 && towerThree.peek() == 1) {
                    System.out.print(
                        "  --| |--       | |         | |    \n" +
                        "----| |----  ---| |---     -| |-   \n");
                } else if(towerTwo.peek() == 3 && towerThree.peek() == 2) {
                    System.out.print(
                        "   -| |-        | |         | |    \n" +
                        "----| |----  ---| |---    --| |--  \n");
                } else if(towerTwo.peek() == 3 && towerThree.peek() == 4){
                    System.out.print(
                        "   -| |-        | |         | |    \n" +
                        "  --| |--    ---| |---  ----| |----\n");
                } else if(towerTwo.peek() == 4 && towerThree.peek() == 1){
                    System.out.print(
                        "  --| |--       | |         | |    \n" +
                        " ---| |---  ----| |----    -| |-   \n");
                } else if(towerTwo.peek() == 4 && towerThree.peek() == 2){
                    System.out.print(
                        "   -| |-        | |         | |    \n" +
                        " ---| |---  ----| |----   --| |--  \n");
                } else if(towerTwo.peek() == 4 && towerThree.peek() == 3){
                    System.out.print(
                        "   -| |-        | |         | |    \n" +
                        "  --| |--   ----| |----  ---| |--- \n");
                }
            } else {
                hold = towerOne.peek();
                towerOne.pop();
                if(towerOne.peek() == 4 && hold == 3) {
                    System.out.print(
                        " ---| |---      | |        -| |-   \n" +
                        "----| |----     | |       --| |--  \n");
                } else if(towerOne.peek() == 4 && hold == 2) {
                    System.out.print(
                        "  --| |--       | |        -| |-   \n" +
                        "----| |----     | |      ---| |--- \n");
                } else if(towerOne.peek() == 4 && hold == 1) {
                    System.out.print(
                        "   -| |-        | |       --| |--  \n" +
                        "----| |----     | |      ---| |--- \n");
                } else if(towerOne.peek() == 3 && hold == 2) {
                    System.out.print(
                        "  --| |--       | |        -| |-   \n" +
                        " ---| |---      | |     ----| |----\n");
                } else if(towerOne.peek() == 3 && hold == 1) {
                    System.out.print(
                        "   -| |-        | |       --| |--  \n" +
                        " ---| |---      | |     ----| |----\n");
                } else if(towerOne.peek() == 2 && hold == 1){
                    System.out.print(
                        "   -| |-        | |      ---| |--- \n" +
                        "  --| |--       | |     ----| |----\n");
                }
                towerOne.push(hold); 
            }
//Tower 1 size = 1
        } else if(towerOne.size() == 2) {
            System.out.println("    | |         | |         | |    ");
            if(towerTwo.size() == 4) {
                if(towerOne.peek() == 1) {
                    System.out.print(
                "    | |       --| |--       | |    \n" +
                "    | |      ---| |---      | |    \n" +
                "   -| |-    ----| |----     | |    \n");
                } else if(towerOne.peek() == 2) {
                    System.out.print(
                "    | |        -| |-        | |    \n" +
                "    | |      ---| |---      | |    \n" +
                "  --| |--   ----| |----     | |    \n");
                } else if(towerOne.peek() == 3) {
                    System.out.print(
                "    | |        -| |-        | |    \n" +
                "    | |       --| |--       | |    \n" +
                " ---| |---  ----| |----     | |    \n");
                } else if(towerOne.peek() == 4){
                    System.out.print(
                "    | |        -| |-        | |    \n" +
                "    | |       --| |--       | |    \n" +
                "----| |----  ---| |---      | |    \n");
                }
            } else if(towerTwo.size() == 3) {
                System.out.println("    | |         | |         | |    ");
                if(towerOne.peek() == 1 && towerThree.peek() == 2) {
                    System.out.print(
                        "    | |      ---| |---      | |    \n" +
                        "   -| |-    ----| |----   --| |--  \n");
                } else if(towerOne.peek() == 1 && towerThree.peek() == 3) {
                    System.out.print(
                        "    | |       --| |--       | |    \n" +
                        "   -| |-    ----| |----  ---| |--- \n");
                } else if(towerOne.peek() == 1 && towerThree.peek() == 4) {
                    System.out.print(
                        "    | |       --| |--       | |    \n" +
                        "   -| |-     ---| |---  ----| |----\n");
                } else if(towerOne.peek() == 2 && towerThree.peek() == 1) {
                    System.out.print(
                        "    | |      ---| |---      | |    \n" +
                        "  --| |--   ----| |----    -| |-   \n");
                } else if(towerOne.peek() == 2 && towerThree.peek() == 3) {
                    System.out.print(
                        "    | |        -| |-        | |    \n" +
                        "  --| |--   ----| |----  ---| |--- \n");
                } else if(towerOne.peek() == 2 && towerThree.peek() == 4) {
                    System.out.print(
                        "    | |        -| |-        | |    \n" +
                        "  --| |--    ---| |---  ----| |----\n");
                } else if(towerOne.peek() == 3 && towerThree.peek() == 1) {
                    System.out.print(
                        "    | |       --| |--       | |    \n" +
                        " ---| |---  ----| |----    -| |-   \n");
                } else if(towerOne.peek() == 3 && towerThree.peek() == 2) {
                    System.out.print(
                        "    | |        -| |-        | |    \n" +
                        " ---| |---  ----| |----   --| |--  \n");
                } else if(towerOne.peek() == 3 && towerThree.peek() == 4){
                    System.out.print(
                        "    | |        -| |-        | |    \n" +
                        " ---| |---    --| |--   ----| |----\n");
                } else if(towerOne.peek() == 4 && towerThree.peek() == 1){
                    System.out.print(
                        "    | |       --| |--       | |    \n" +
                        "----| |----  ---| |---     -| |-   \n");
                } else if(towerOne.peek() == 4 && towerThree.peek() == 2){
                    System.out.print(
                        "    | |        -| |-        | |    \n" +
                        "----| |----  ---| |---    --| |--  \n");
                } else if(towerOne.peek() == 4 && towerThree.peek() == 3){
                    System.out.print(
                        "    | |        -| |-        | |    \n" +
                        "----| |----   --| |--    ---| |--- \n");
                }
            } else if(towerTwo.size() == 2) {
                System.out.println("    | |         | |         | |    ");
                if(towerOne.peek() == 1 && towerTwo.peek() == 2) {
                    System.out.print(
                        "    | |         | |      ---| |--- \n" +
                        "   -| |-      --| |--   ----| |----\n");
                } else if(towerOne.peek() == 1 && towerTwo.peek() == 3) {
                    System.out.print(
                        "    | |         | |       --| |--  \n" +
                        "   -| |-     ---| |---  ----| |----\n");
                } else if(towerOne.peek() == 1 && towerTwo.peek() == 4) {
                    System.out.print(
                        "    | |         | |       --| |--  \n" +
                        "   -| |-    ----| |----  ---| |--- \n");
                } else if(towerOne.peek() == 2 && towerTwo.peek() == 1) {
                    System.out.print(
                        "    | |         | |      ---| |--- \n" +
                        "  --| |--      -| |-    ----| |----\n");
                } else if(towerOne.peek() == 2 && towerTwo.peek() == 3) {
                    System.out.print(
                        "    | |         | |        -| |-   \n" +
                        "  --| |--    ---| |---  ----| |----\n");
                } else if(towerOne.peek() == 2 && towerTwo.peek() == 4) {
                    System.out.print(
                        "    | |         | |        -| |-   \n" +
                        "  --| |--   ----| |----  ---| |--- \n");
                } else if(towerOne.peek() == 3 && towerTwo.peek() == 1) {
                    System.out.print(
                        "    | |         | |       --| |--  \n" +
                        " ---| |---     -| |-    ----| |----\n");
                } else if(towerOne.peek() == 3 && towerTwo.peek() == 2) {
                    System.out.print(
                        "    | |         | |        -| |-   \n" +
                        " ---| |---    --| |--   ----| |----\n");
                } else if(towerOne.peek() == 3 && towerTwo.peek() == 4){
                    System.out.print(
                        "    | |         | |        -| |-   \n" +
                        " ---| |---  ----| |----   --| |--  \n");
                } else if(towerOne.peek() == 4 && towerTwo.peek() == 1){
                    System.out.print(
                        "    | |         | |       --| |--  \n" +
                        "----| |----    -| |-     ---| |--- \n");
                } else if(towerOne.peek() == 4 && towerTwo.peek() == 2){
                    System.out.print(
                        "    | |         | |        -| |-   \n" +
                        "----| |----   --| |--    ---| |--- \n");
                } else if(towerOne.peek() == 4 && towerTwo.peek() == 3){
                    System.out.print(
                        "    | |         | |        -| |-   \n" +
                        "----| |----  ---| |---    --| |--  \n");
                }
            } else {
                if(towerOne.peek() == 1) {
                    System.out.print(
                        "    | |         | |      --| |--  \n" +
                        "    | |         | |     ---| |--- \n" +
                        "   -| |-        | |    ----| |----\n");
                } else if(towerOne.peek() == 2) {
                    System.out.print(
                        "    | |         | |       -| |-   \n" +
                        "    | |         | |     ---| |--- \n" +
                        "  --| |--       | |    ----| |----\n");
                } else if(towerOne.peek() == 3) {
                    System.out.print(
                        "    | |         | |       -| |-   \n" +
                        "    | |         | |      --| |--  \n" +
                        " ---| |---      | |    ----| |----\n");
                } else {
                    System.out.print(
                        "    | |          | |      -| |-   \n" +
                        "    | |          | |     --| |--  \n" +
                        "----| |----      | |    ---| |--- \n");
                }
            }
//Tower 1 size = 0
        } else {
            if(towerTwo.size() == 5) {
                System.out.print(
                    "    | |        -| |-        | |    \n" +
                    "    | |       --| |--       | |    \n" +
                    "    | |      ---| |---      | |    \n" +
                    "    | |     ----| |----     | |    \n");
            } else if(towerTwo.size() == 4) {
            if(towerThree.peek() == 1) {
                    System.out.print(
                        "    | |         | |         | |    \n" +
                        "    | |       --| |--       | |    \n" +
                        "    | |      ---| |---      | |    \n" +
                        "    | |     ----| |----    -| |-   \n");
                } else if(towerThree.peek() == 2) {
                    System.out.print(
                        "    | |         | |         | |    \n" +
                        "    | |        -| |-        | |    \n" +
                        "    | |      ---| |---      | |    \n" +
                        "    | |     ----| |----   --| |--  \n");
                } else if(towerThree.peek() == 3) {
                    System.out.print(
                        "    | |         | |         | |    \n" +
                        "    | |        -| |-        | |    \n" +
                        "    | |       --| |--       | |    \n" +
                        "    | |     ----| |----  ---| |--- \n");
                } else if(towerThree.peek() == 4){
                    System.out.print(
                        "    | |         | |         | |    \n" +
                        "    | |        -| |-        | |    \n" +
                        "    | |       --| |--       | |    \n" +
                        "    | |      ---| |---  ----| |----\n");
                }
            } else if(towerTwo.size() == 3) {
                hold = towerTwo.peek();
                towerTwo.pop();
                if(towerTwo.peek() == 4 && hold == 3) {
                    System.out.print(
                        "     | |     ---| |---     -| |-   \n" +
                        "     | |    ----| |----   --| |--  \n");
                } else if(towerTwo.peek() == 4 && hold == 2) {
                    System.out.print(
                        "     | |      --| |--      -| |-   \n" +
                        "     | |    ----| |----  ---| |--- \n");
                } else if(towerTwo.peek() == 4 && hold == 1) {
                    System.out.print(
                        "     | |       -| |-      --| |--  \n" +
                        "     | |    ----| |----  ---| |--- \n");
                } else if(towerTwo.peek() == 3 && hold == 2) {
                    System.out.print(
                        "     | |      --| |--      -| |-   \n" +
                        "     | |     ---| |---  ----| |----\n");
                } else if(towerTwo.peek() == 3 && hold == 1) {
                    System.out.print(
                        "     | |       -| |-      --| |--  \n" +
                        "     | |     ---| |---  ----| |----\n");
                } else if(towerTwo.peek() == 2 && hold == 1){
                    System.out.print(
                        "     | |       -| |-     ---| |--- \n" +
                        "     | |      --| |--   ----| |----\n");
                } 
                towerTwo.push(hold);
            } else if(towerTwo.size() == 2) {
                if(towerTwo.peek() == 1) {
                    System.out.print(
                        "    | |         | |         | |    \n" +
                        "    | |         | |       --| |--  \n" +
                        "    | |         | |      ---| |--- \n" +
                        "    | |        -| |-    ----| |----\n");
                } else if(towerTwo.peek() == 2) {
                    System.out.print(
                        "    | |         | |         | |    \n" +
                        "    | |         | |        -| |-   \n" +
                        "    | |         | |      ---| |--- \n" +
                        "    | |       --| |--   ----| |----\n");
                } else if(towerTwo.peek() == 3) {
                    System.out.print(
                        "    | |         | |         | |    \n" +
                        "    | |         | |        -| |-   \n" +
                        "    | |         | |       --| |--  \n" +
                        "    | |      ---| |---  ----| |----\n");
                } else if(towerTwo.peek() == 4){
                    System.out.print(
                        "    | |         | |         | |    \n" +
                        "    | |         | |        -| |-   \n" +
                        "    | |         | |       --| |--  \n" +
                        "    | |     ----| |----  ---| |--- \n");
                }
            } else {
                System.out.print(
                    "    | |         | |        -| |-   \n" +
                    "    | |         | |       --| |--  \n" +
                    "    | |         | |      ---| |--- \n" +
                    "    | |         | |     ----| |----\n");
                    wincon = 4;
            }

        }

        System.out.println("-----------------------------------");
            
    }

    public void Quit() {
        if(Quit == 1) {
            System.out.println("Quitting game... \n Thank you for playing!");
        } else {
            System.out.println("Well done!!! Congradulations on beating Tower of Hanoi! \n Thank you for playing!");
        }
    }
}