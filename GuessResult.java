/**
 * Represents the result of a guess
 */
public class GuessResult {
    private int guess;
    private int resultCode;   // e.g., -1 = too low, 0 = correct, 1 = too high
    private int attemptsUsed;

    public GuessResult(int guess, int resultCode, int attemptsUsed) {
        this.guess = guess;
        this.resultCode = resultCode;
        this.attemptsUsed = attemptsUsed;
    }

    // Getters
    public int getGuess() { return guess; }
    public int getResultCode() { return resultCode; }
    public int getAttemptsUsed() { return attemptsUsed; }

    @Override
    public String toString() {
        String result;
        switch(resultCode) {
            case -1: result = "Too low"; break;
            case 0: result = "Correct"; break;
            case 1: result = "Too high"; break;
            default: result = "Unknown"; break;
        }
        return "Guess: " + guess + ", Result: " + result + ", Attempts used: " + attemptsUsed;
    }
}