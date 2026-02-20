package teachingchildrenproject;

public class RetryActivity {

    private int attempts = 0;

    public void incrementAttempts() {
        attempts++;
    }

    public int getAttempts() {
        return attempts;
    }

    public void retry() {
        System.out.println("Retrying... Attempt number: " + attempts);
    }
}