package studyassistant.main;

import studyassistant.challenge.ChallengeGenerator;
import studyassistant.breakmanager.BreakManager;
import studyassistant.reward.RewardSystem;
import studyassistant.progress.ProgressTracker;
import studyassistant.utils.QuoteGenerator;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ChallengeGenerator challengeGen = new ChallengeGenerator();
        BreakManager breakManager = new BreakManager();
        RewardSystem rewardSystem = new RewardSystem();
        ProgressTracker progress = new ProgressTracker();
        QuoteGenerator quoteGen = new QuoteGenerator();

        // Get subjects from user (one time input only)
        System.out.println("Hey, Welcome to the Study Assistant. Please Enter your name (this will be taken as username for all future app credentials):");
        String username = scanner.nextLine();
        System.out.println("Enter your subjects (comma separated):");
        String[] subjectArr = scanner.nextLine().split(",");
        List<String> subjects = new ArrayList<>();
        for (String s : subjectArr) {
            if (!s.trim().isEmpty()) subjects.add(s.trim());
        }
        challengeGen.setSubjects(subjects);

        while (true) {
            System.out.println("\n**--- Smart Study Assistant ----**");
            System.out.println("1. Start Study Session");
            System.out.println("2. View Progress");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                System.out.print("Enter difficulty (easy, medium, hard, boss, lockedin): ");
                String difficulty = scanner.nextLine();


                System.out.print("Enter study time in minutes (min 20): ");
                int studyMinutes = 1;
                try {
                    studyMinutes = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Using 20 minutes.");
                }


                String challenge = challengeGen.getChallenge(difficulty);
                System.out.println("\nYour Challenge: " + challenge);
               

                breakManager.startSession(studyMinutes);
                

                System.out.print("Did you complete the challenge? (yes/no): ");
                String completed = scanner.nextLine();
                if (completed.equalsIgnoreCase("yes")) {
                    int points = rewardSystem.getPoints(difficulty);
                    progress.addProgress(points);
                    System.out.println("Great, " + username + " ! You earned " + points + " points.");
                } else {
                    System.out.println("Keep trying! You'll get it next time.");
                }
                


                System.out.print("Did you get distracted? (yes/no): ");
                String distracted = scanner.nextLine();
                if (distracted.equalsIgnoreCase("yes")) {
                    progress.addDistraction();
                }
                

                
                System.out.println("\nMotivation: " + quoteGen.getQuote());
            } else if (choice.equals("2")) {
                progress.showProgress();
            } else if (choice.equals("3")) {
                System.out.println("Goodbye! See you next time back on the platform. Stay productive. Take care of your health as well");
                break;
            } else {
                System.out.println("Invalid option. Try again from the above given options.");
            }
        }
        scanner.close();
    }
}
