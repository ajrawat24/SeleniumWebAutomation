package TestComponents;


import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class retryFailedCase implements IRetryAnalyzer {

    private int retryCount = 0;
    private static final int maxRetryCount = 1; // retry twice max

    @Override
    public boolean retry(ITestResult result) {
        if (retryCount < maxRetryCount) {
            retryCount++;
            System.out.println("Retrying test " + result.getName() +
                    " (" + retryCount + " of " + maxRetryCount + ")");
            return true; // Retry the test
        }
        return false; // Stop retrying
    }
}
