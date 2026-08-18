package studyassistant.progress;

public class ProgressTracker {
    private int totalPoints = 0;
    private int challengesCompleted = 0;
    private int distractions = 0;

    // Adds points and increments the completed challenges 
    public void addProgress(int points) {
        totalPoints += points;
        challengesCompleted++;
    }

    // Increment distraction count. Later can be modified using AI which can know when user changes from the app
    public void addDistraction() {
        distractions++;
    }

    // Prints progress and focus score
    public void showProgress() {
        int focusScore = 100 - distractions * 10;
        if (focusScore < 0) focusScore = 0;
        System.out.println("Total Points: " + totalPoints);
        System.out.println("Challenges Completed: " + challengesCompleted);
        System.out.println("Distractions: " + distractions);
        System.out.println("Focus Score: " + focusScore);
        if (focusScore == 100) System.out.println("Damn! Great Work, you were distracted "+ distractions + "times in this session. Keep going...");
    }
}
