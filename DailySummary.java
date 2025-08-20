package termProject;

import java.io.Serializable;
import java.util.Date;

class DailySummary implements Serializable {
    private static final long serialVersionUID = 1L;
    private Date date;
    private int totalWorkSeconds;
    private int totalBreakSeconds;
    private int totalSkippedSeconds;

    public DailySummary() { 
        this.date = new Date();
        this.totalWorkSeconds = 0;
        this.totalBreakSeconds = 0;
        this.totalSkippedSeconds = 0;
    }

    public Date getDate() {
        return date;
    }

    public void addWorkTime(int seconds) {
        this.totalWorkSeconds += seconds;
    }

    public void addBreakTime(int seconds) {
        this.totalBreakSeconds += seconds;
    }

    public void addSkippedTime(int seconds) {
        this.totalSkippedSeconds += seconds;
    }

    public void displaySummary(String userName) {
        System.out.println("\n==================================");
        System.out.println("DAILY SUMMARY FOR " + userName.toUpperCase());
        System.out.println("==================================");
        System.out.println("Date: " + date);
        System.out.println("Total Work Time: " + formatTime(totalWorkSeconds));
        System.out.println("Total Break Time: " + formatTime(totalBreakSeconds));
        System.out.println("Total Skipped Time: " + formatTime(totalSkippedSeconds));
        System.out.println("----------------------------------");
    }

    private String formatTime(int totalSeconds) {
        int h = totalSeconds / 3600;
        int m = (totalSeconds % 3600) / 60;
        int s = totalSeconds % 60;
        return String.format("%02d hours, %02d minutes, %02d seconds", h, m, s);
    }
}