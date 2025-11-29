import java.util.Random;

/**
 * Represents the number guessing game
 */
public class NumberGuessGame {
    private GameSettings settings;
    private int targetNumber;
    private int attemptsMade;

    public NumberGuessGame(GameSettings settings) {
        this.settings = settings;
        startNewGame();
    }

    // Start a new game
    public void startNewGame() {
        Random rand = new Random();
        targetNumber = rand.nextInt(settings.getMaxNumber() - settings.getMinNumber() + 1) + settings.getMinNumber();
        attemptsMade = 0;
    }

    // Make a guess and return a result code
    public int makeGuess(int guess) {
        attemptsMade++;
        if (guess < targetNumber) return -1;
        else if (guess > targetNumber) return 1;
        else return 0;
    }

    public int getAttemptsMade() { return attemptsMade; }
    public boolean isGameOver() { return attemptsMade >= settings.getMaxAttempts(); }
    public int getTargetNumber() { return targetNumber; }

    @Override
    public String toString() {
        return "NumberGuessGame [targetNumber=" + targetNumber + ", attemptsMade=" + attemptsMade + "]";
    }
}
