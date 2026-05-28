/*
 * TicTacToe
 * UC8 controls the continuous game loop and alternates
 * turns until the game ends.
 */

public class TicTacToe {

    static boolean isHumanTurn = true;
    static boolean gameOver = false;

    /*
     * Entry point of the program. Demonstrates the structure
     * of a continuous game loop.
     */
    public static void main(String[] args) {

        while (!gameOver) {

            if (isHumanTurn) {

                System.out.println("Human Turn");

                // Human move logic here

            } else {

                System.out.println("Computer Turn");

                // Computer move logic here

            }

            // Check win/draw conditions here

            // Switch turn
            isHumanTurn = !isHumanTurn;

            /*
             * Temporary stopping condition so program
             * does not run forever during demo
             */
            gameOver = true;
        }

        System.out.println("Game Over");
    }
}