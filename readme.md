# Random Study Generator and Break Manager

A Java-based study assistant that helps students turn their syllabus into randomized study challenges, manage focused study sessions, and track progress through a simple reward system.

## Features

### 🎯 Random Study Challenge Generator

* Accepts subjects or syllabus topics from the user.
* Generates random study challenges based on the selected difficulty.
* Supports multiple difficulty levels:

  * Easy
  * Medium
  * Hard
  * Boss
  * Locked In

### ⏱️ Study and Break Timer

* Starts a focused study session using a countdown timer.
* Enforces a minimum study duration.
* Automatically starts a break after the study session.
* Uses a 5-minute break period.

### 🏆 Reward System

Points are awarded according to challenge difficulty:

| Difficulty | Points |
| ---------- | -----: |
| Easy       |     50 |
| Medium     |    100 |
| Hard       |    150 |
| Boss       |    250 |
| Locked In  |    500 |

### 📊 Progress Tracking

Tracks:

* Total points
* Challenges completed
* Number of distractions
* Focus score

The current focus score is calculated from the number of recorded distractions.

### 💬 Motivational Quotes

* Generates a random motivational quote after study activities.
* Provides short messages intended to encourage consistent studying.

## Project Structure

```text
studyassistant/
├── breakmanager/
│   └── BreakManager.java
├── challenge/
│   └── ChallengeGenerator.java
├── main/
│   └── Main.java
├── progress/
│   └── ProgressTracker.java
├── reward/
│   └── RewardSystem.java
└── utils/
    └── QuoteGenerator.java
```

## Technologies Used

* Java
* Java Collections Framework
* Object-Oriented Programming
* `Scanner` for user input
* `Random` for challenge and quote generation
* Java `Thread` and `sleep()` for countdown timers

## How It Works

1. The user enters their name.
2. The user provides their subjects or syllabus topics.
3. A difficulty level is selected.
4. The application generates a random study challenge.
5. The user completes the study session.
6. A break timer starts automatically.
7. Points are awarded according to the selected difficulty.
8. Progress information such as points, completed challenges, and distractions is tracked.
9. A motivational quote can be generated during the session.

## Getting Started

### Prerequisites

* Java Development Kit (JDK) installed on your system.
* A Java IDE or terminal capable of compiling and running Java programs.

### Running the Project

Clone the repository:

```bash
git clone https://github.com/jefrinofficial182025-droid/Random-study-generator-and-Break-Manager-Java.git
```

Navigate into the project:

```bash
cd Random-study-generator-and-Break-Manager-Java
```

Compile and run the `Main` class using your preferred Java IDE or Java compiler.

## Current Limitations

The current version is a console-based Java application.

User data and progress are currently stored only during the running session and are not persisted between program executions.

## Future Improvements

* Build a JavaFX graphical user interface.
* Add persistent storage for user progress.
* Add study streaks and session history.
* Add detailed study statistics.
* Improve challenge generation with more varied challenge types.
* Add user accounts and saved profiles.
* Explore AI-powered personalized study challenges.

## Author

**Jefrin**

A student project focused on applying Java, OOP, collections, and basic application architecture to a practical study-management tool.
