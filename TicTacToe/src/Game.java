import java.util.Scanner;

public class Game {
    private final Board board;
    private final AIPlayer ai;
    private final Scanner scanner;
    private final char humanSymbol = 'X';
    private final char aiSymbol = 'O';

    public Game(boolean useAlphaBeta) {
        this.board = new Board();
        this.ai = new AIPlayer(aiSymbol, humanSymbol, useAlphaBeta);
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("Welcome to Tic-Tac-Toe!");
        System.out.println("You are " + humanSymbol + ". AI is " + aiSymbol + ".");
        System.out.println("Enter row and column numbers from 1 to 3.");
        System.out.println();

        //human goes first
        char currentPlayer = humanSymbol;

        //main loop
        while (true) {
            //shows board each turn
            board.printBoard();

            //checks turn
            if (currentPlayer == humanSymbol) {
                humanTurn();
            } else {
                aiTurn();
            }

            //checks for winner
            char winner = board.checkWinner();
            if (winner == humanSymbol) {
                board.printBoard();
                System.out.println("You win!");
                break;
            } else if (winner == aiSymbol) {
                board.printBoard();
                System.out.println("AI wins!");
                break;
            } else if (board.isFull()) {
                board.printBoard();
                System.out.println("It's a draw!");
                break;
            }

            //switch turns
            currentPlayer = (currentPlayer == humanSymbol) ? aiSymbol : humanSymbol;
        }

        scanner.close();
    }

    private void humanTurn() {
        while (true) {
            try {
                //asks for row and column
                System.out.print("Enter row (1-3): ");
                int row = scanner.nextInt() - 1;

                System.out.print("Enter column (1-3): ");
                int col = scanner.nextInt() - 1;

                //places move
                if (board.makeMove(row, col, humanSymbol)) {
                    break;
                } else {
                    System.out.println("Invalid move. Try again.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter numbers only.");
                scanner.nextLine();
            }
        }
    }

    private void aiTurn() {
        System.out.println("AI is thinking...");
        //AI makes best move
        AIPlayer.Move bestMove = ai.findBestMove(board);

        if (bestMove != null) {
            board.makeMove(bestMove.row, bestMove.col, aiSymbol);
            System.out.println("AI chose row " + (bestMove.row + 1) + ", column " + (bestMove.col + 1));
            System.out.println("Positions evaluated: " + ai.getNodesEvaluated());
        }
    }
}