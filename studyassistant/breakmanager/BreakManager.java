package studyassistant.breakmanager;

public class BreakManager {
    private static final int minimumStudyTime = 20;
    private static final int breakTime = 5;

    // Starts a study session and break with countdown timers
    public void startSession(int studyMinutes) {
        if (studyMinutes < minimumStudyTime) {
            studyMinutes = minimumStudyTime;
        }
        System.out.println("Study session started! (" + studyMinutes + " minutes)");
        countdown(studyMinutes * 60,"Study time left");
        System.out.println("Time for a break!");
        countdown(breakTime * 60, "Break time left");
        System.out.println("Break over! Back to study.");
    }

    // Countdown timer
    private void countdown(int totalSeconds, String StudytimeLeft) {
        for (int i = totalSeconds; i > 0; i--) {
            int minutes = i / 60;
            int seconds = i % 60;
            System.out.printf("%s: %02d:%02d\r", StudytimeLeft, minutes, seconds);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("\nTimer interrupted.");
                break;
            }
        }
        System.out.println();
    }
}
