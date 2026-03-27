public class Main {
    public static void main(String[] args) {
        Game game = new Game(true); // true = use alpha-beta pruning, false = plain minimax
        game.start();
    }
}