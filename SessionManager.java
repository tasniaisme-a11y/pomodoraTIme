package termProject;

import java.io.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

class SessionManager {
    private DailySummary dailySummary;
    private static final String FILE_NAME = "pomodoro_report.ser";

    public SessionManager() {
        this.dailySummary = loadSummary();
    }

    public void addWorkTime(int seconds) {
        dailySummary.addWorkTime(seconds);
    }

    public void addBreakTime(int seconds) {
        dailySummary.addBreakTime(seconds);
    }

    public void addSkippedTime(int seconds) {
        dailySummary.addSkippedTime(seconds);
    }

    public void showDailySummary(String userName) {
        dailySummary.displaySummary(userName);
    }

    public void saveSummary() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(dailySummary);
            System.out.println("\nProgress saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving progress: " + e.getMessage());
        }
    }

    private DailySummary loadSummary() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            DailySummary loadedSummary = (DailySummary) ois.readObject();
            if (isSameDay(loadedSummary.getDate(), LocalDate.now())) {
                System.out.println("\nLoading existing progress...");
                return loadedSummary;
            } else {
                System.out.println("\nStarting a new daily session...");
                return new DailySummary();
            }
        } catch (FileNotFoundException e) {
            System.out.println("\nNo previous progress found. Starting new session.");
            return new DailySummary();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading previous progress: " + e.getMessage());
            return new DailySummary();
        }
    }
    
    private boolean isSameDay(Date d1, LocalDate d2) {
        LocalDate localDate1 = d1.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        return localDate1.isEqual(d2);
    }
}