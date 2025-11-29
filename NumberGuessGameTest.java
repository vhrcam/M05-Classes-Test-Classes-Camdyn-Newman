public class NumberGuessGameTest {
    public static void main(String[] args) {
        // Create game settings
        GameSettings settings = new GameSettings(1, 50, 5);

        // Test GameSettings
        System.out.println(settings);
        System.out.println("Settings valid? " + settings.validate());

        // Create game
        NumberGuessGame game = new NumberGuessGame(settings);
        System.out.println(game);

        // Make some guesses
        int[] guesses = {10, 25, 40, 45, 50};
        for (int guess : guesses) {
            int result = game.makeGuess(guess);
            GuessResult gr = new GuessResult(guess, result, game.getAttemptsMade());
            System.out.println(gr);
            if (result == 0) {
                System.out.println("You guessed the number!");
                break;
            }
            if (game.isGameOver()) {
                System.out.println("Game over! The number was " + game.getTargetNumber());
                break;
            }
        }
    }
}
