package studyassistant.challenge;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ChallengeGenerator {
    private List<String> subjects;
    private Random random;

    public ChallengeGenerator() {
        this.subjects = new ArrayList<>();
        this.random = new Random();
    }

    // Accepts a list of subjects/syllabus from the user
    public void setSubjects(List<String> subjects) {
        this.subjects = subjects;
    }

    // Returns a random challenge based on difficulty
    public String getChallenge(String difficulty) {
        if (subjects == null || subjects.isEmpty()) {
            return "No subjects provided. Please add subjects first.";
        }
        String subject = subjects.get(random.nextInt(subjects.size()));
        String challenge = "";
        switch (difficulty.toLowerCase()) {
            case "easy":
                challenge = "Solve 5 problems from " + subject;
                break;
            case "medium":
                challenge = "Revise notes of " + subject;
                break;
            case "hard":
                challenge = "Study a new chapter in " + subject ;
                break;
            case "boss":
                challenge = "Complete a practice test in " + subject;
                break;
            case "lockedin":
                challenge = "Teach a friend a topic from " + subject;
                break;
            default:
                challenge = "Unknown difficulty. Please choose: easy, medium, hard, boss, or lockedin.";
        }
        return challenge;
    }
}
