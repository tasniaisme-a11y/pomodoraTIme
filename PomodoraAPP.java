package termProject;

import java.io.*;
import java.util.InputMismatchException;
import java.util.Scanner;

class PomodoroApp {
    private Scanner scanner;
    private User user;
    private TimerSettings timerSettings;
    private SessionManager sessionManager;

    public PomodoroApp() {
        scanner = new Scanner(System.in);
        user = new User();
        timerSettings = new TimerSettings();
        sessionManager = new SessionManager();
    }

    public void start() {
        getUserInfo();
        
       
        boolean runAgain = true;
        while (runAgain) {
            getTimerSettings();
            runSessions();
            showCompletionMessage();
            sessionManager.showDailySummary(user.getName());
            sessionManager.saveSummary();
            
            System.out.println("\nDo you want to start another session? (yes/no)");
            String choice = scanner.nextLine().toLowerCase();
            if (!choice.equals("yes")) {
                runAgain = false;
            }
        }
        
        scanner.close();
        System.out.println("Thank you for using the Pomodoro Timer!");
    }

    private void getUserInfo() {
        System.out.println("WELCOME TO POMODORO TIMER");
        System.out.print("Enter your name: ");
        user.setName(scanner.nextLine());

        System.out.print("Name your task: ");
        user.setTaskName(scanner.nextLine());
    }

    private void getTimerSettings() {
        System.out.println("\nWORK DURATION");
        timerSettings.setWorkTime(
            getInput("Hours: ", 0, 23),
            getInput("Minutes: ", 0, 59),
            getInput("Seconds: ", 0, 59)
        );

        System.out.println("\nBREAK DURATION");
        timerSettings.setBreakTime(
            getInput("Hours: ", 0, 23),
            getInput("Minutes: ", 0, 59),
            getInput("Seconds: ", 0, 59)
        );

        timerSettings.setTotalSessions(getInput("\nNumber of sessions: ", 1, 10));
    }

    private int getInput(String prompt, int min, int max) {
        int value;
        while (true) {
            System.out.print(prompt);
            try {
                value = scanner.nextInt();
                scanner.nextLine();
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Please enter a number between " + min + " and " + max);
            } catch (InputMismatchException e) {
                System.out.println("Numbers only, please!");
                scanner.nextLine();
            }
        }
    }

    private void runSessions() {
        System.out.println("\nStarting " + user.getTaskName() + " for " + user.getName());
        System.out.println("Total sessions: " + timerSettings.getTotalSessions());

        for (int i = 1; i <= timerSettings.getTotalSessions(); i++) {
            runSession(i);
        }
    }

    private void runSession(int sessionNumber) {
        System.out.println("\nSESSION " + sessionNumber + " STARTED!");

        int workTime = timerSettings.getWorkHours() * 3600 + timerSettings.getWorkMinutes() * 60 + timerSettings.getWorkSeconds();
        int remainingWorkTime = countDown("WORK", workTime);
        sessionManager.addWorkTime(workTime - remainingWorkTime);
        sessionManager.addSkippedTime(remainingWorkTime);

        if (sessionNumber == timerSettings.getTotalSessions()) {
            return;
        }

        showMotivationalMessage();
        int breakTime = timerSettings.getBreakHours() * 3600 + timerSettings.getBreakMinutes() * 60 + timerSettings.getBreakSeconds();
        int remainingBreakTime = countDown("BREAK", breakTime);
        sessionManager.addBreakTime(breakTime - remainingBreakTime);
        sessionManager.addSkippedTime(remainingBreakTime);
    }

    private int countDown(String type, int totalSeconds) {
        System.out.println("\nPress 'p' to pause, 's' to skip.");
        while (totalSeconds > 0) {
            int h = totalSeconds / 3600;
            int m = (totalSeconds % 3600) / 60;
            int s = totalSeconds % 60;

            System.out.printf("\r%s: %02d:%02d:%02d remaining", type, h, m, s);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("\nTimer interrupted!");
                return totalSeconds;
            }

            try {
                if (System.in.available() > 0) {
                    char input = (char) System.in.read();
                    if (input == 'p' || input == 'P') {
                        pauseTimer();
                    } else if (input == 's' || input == 'S') {
                        System.out.println("\nSkipped!");
                        return totalSeconds;
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }

            totalSeconds--;
        }

        System.out.println("\r" + type + " time complete!            ");
        return 0;
    }

    private void pauseTimer() {
        System.out.println("\nTimer Paused. Press 'r' to resume.");
        try {
            while (true) {
                if (System.in.available() > 0) {
                    char input = (char) System.in.read();
                    if (input == 'r' || input == 'R') {
                        System.out.println("\nResuming timer...");
                        return;
                    }
                }
                Thread.sleep(100);
            }
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    private void showMotivationalMessage() {
        String[] messages = {
            "Great job " + user.getName() + "! Keep going!",
            "You're doing awesome " + user.getName() + "!",
            "Stay focused " + user.getName() + "!",
            "Almost there " + user.getName() + "!",
            "You got this " + user.getName() + "!"
        };

        System.out.println("\n" + messages[(int)(Math.random() * messages.length)]);
    }

    private void showCompletionMessage() {
        System.out.println("\nCONGRATULATIONS " + user.getName().toUpperCase() + "!");
        System.out.println("YOU COMPLETED " + timerSettings.getTotalSessions() + " SESSIONS OF " + user.getTaskName() + "!");

        String[] dance = {"\\o/", "|o|", "/o\\", "~o~"};
        for (int i = 0; i < 10; i++) {
            System.out.print("\r" + dance[i % dance.length] + " DONE! " + dance[i % dance.length]);
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                // Continue if interrupted
            }
        }

        System.out.println("\n\nHow do you feel?");
        System.out.println("1. Productive\t2. Tired\t3. Happy\t4. Need rest");
        System.out.print("Enter your choice (1-4): ");
        int feeling = getInput("", 1, 4);

        String[] feelings = {"Productive", "Tired", "Happy", "Need rest"};
        System.out.println("\nThanks for using Pomodoro Timer! You feel: " + feelings[feeling - 1]);
    }
}