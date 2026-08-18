package studyassistant.reward;

public class RewardSystem {
    // Returns points based on the difficulty level
    public int getPoints(String difficulty) {
        if (difficulty == null) return 0;
        switch (difficulty.toLowerCase()) {
            case "easy":
                return 50;
            case "medium":
                return 100;
            case "hard":
                return 150;
            case "boss":
                return 250;
            case "lockedin":
                return 500;
            default:
                return 0;
        }
    }
}
