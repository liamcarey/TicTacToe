import java.util.List;

public class AIPlayer {
    private final char aiSymbol;
    private final char humanSymbol;
    private final boolean useAlphaBeta;
    private int nodesEvaluated;

    public AIPlayer(char aiSymbol, char humanSymbol, boolean useAlphaBeta) {
        this.aiSymbol = aiSymbol;
        this.humanSymbol = humanSymbol;
        this.useAlphaBeta = useAlphaBeta;
        this.nodesEvaluated = 0;
    }

    public int getNodesEvaluated() {
        return nodesEvaluated;
    }

    //finds best possibe move
    public Move findBestMove(Board board) {
        nodesEvaluated = 0;
        int bestScore = Integer.MIN_VALUE;
        Move bestMove = null;

        List<int[]> availableMoves = board.getAvailableMoves();

        for (int[] move : availableMoves) {
            board.makeMove(move[0], move[1], aiSymbol);

            int score;
            //evaluates move with minmax or alpha beta
            if (useAlphaBeta) {
                score = minimaxAlphaBeta(board, 0, false, Integer.MIN_VALUE, Integer.MAX_VALUE);
            } else {
                score = minimax(board, 0, false);
            }

            board.undoMove(move[0], move[1]);

            if (score > bestScore) {
                bestScore = score;
                bestMove = new Move(move[0], move[1]);
            }
        }

        return bestMove;
    }

    //minmax algo
    private int minimax(Board board, int depth, boolean isMaximizing) {
        nodesEvaluated++;

        char winner = board.checkWinner();
        if (winner == aiSymbol) {
            return 10 - depth;
        }
        if (winner == humanSymbol) {
            return depth - 10;
        }
        if (board.isFull()) {
            return 0;
        }

        if (isMaximizing) {
            int bestScore = Integer.MIN_VALUE;

            for (int[] move : board.getAvailableMoves()) {
                board.makeMove(move[0], move[1], aiSymbol);
                int score = minimax(board, depth + 1, false);
                board.undoMove(move[0], move[1]);
                bestScore = Math.max(bestScore, score);
            }

            return bestScore;
        } else {
            int bestScore = Integer.MAX_VALUE;

            for (int[] move : board.getAvailableMoves()) {
                board.makeMove(move[0], move[1], humanSymbol);
                int score = minimax(board, depth + 1, true);
                board.undoMove(move[0], move[1]);
                bestScore = Math.min(bestScore, score);
            }

            return bestScore;
        }
    }

    //minmax with alpha beta pruning
    private int minimaxAlphaBeta(Board board, int depth, boolean isMaximizing, int alpha, int beta) {
        nodesEvaluated++;

        char winner = board.checkWinner();
        if (winner == aiSymbol) {
            return 10 - depth;
        }
        if (winner == humanSymbol) {
            return depth - 10;
        }
        if (board.isFull()) {
            return 0;
        }

        //ai tries to maximize score
        if (isMaximizing) {
            int bestScore = Integer.MIN_VALUE;

            for (int[] move : board.getAvailableMoves()) {
                board.makeMove(move[0], move[1], aiSymbol);
                int score = minimaxAlphaBeta(board, depth + 1, false, alpha, beta);
                board.undoMove(move[0], move[1]);

                bestScore = Math.max(bestScore, score);
                alpha = Math.max(alpha, bestScore);

                if (beta <= alpha) {
                    break;
                }
            }

            return bestScore;
        } else {
            int bestScore = Integer.MAX_VALUE;

            for (int[] move : board.getAvailableMoves()) {
                board.makeMove(move[0], move[1], humanSymbol);
                int score = minimaxAlphaBeta(board, depth + 1, true, alpha, beta);
                board.undoMove(move[0], move[1]);

                bestScore = Math.min(bestScore, score);
                beta = Math.min(beta, bestScore);

                if (beta <= alpha) {
                    break;
                }
            }

            return bestScore;
        }
    }

    public static class Move {
        int row;
        int col;

        public Move(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }
}