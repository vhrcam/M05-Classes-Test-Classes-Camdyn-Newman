/**
 * Represents the configuration settings
 */
public class GameSettings {
    private int minNumber;
    private int maxNumber;
    private int maxAttempts;

    // Default constructor
    public GameSettings() {
        this.minNumber = 1;
        this.maxNumber = 100;
        this.maxAttempts = 10;
    }

    public GameSettings(int min, int max, int attempts) {
        this.minNumber = min;
        this.maxNumber = max;
        this.maxAttempts = attempts;
    }

    // Getters and setters
    public int getMinNumber() { return minNumber; }
    public void setMinNumber(int min) { this.minNumber = min; }

    public int getMaxNumber() { return maxNumber; }
    public void setMaxNumber(int max) { this.maxNumber = max; }

    public int getMaxAttempts() { return maxAttempts; }
    public void setMaxAttempts(int attempts) { this.maxAttempts = attempts; }

    // Validate settings
    public boolean validate() {
        return minNumber < maxNumber && maxAttempts > 0;
    }

    @Override
    public String toString() {
        return "GameSettings [min=" + minNumber + ", max=" + maxNumber + ", maxAttempts=" + maxAttempts + "]";
    }
}
