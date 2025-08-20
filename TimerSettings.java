package termProject;

class TimerSettings {
    private int workHours, workMinutes, workSeconds;
    private int breakHours, breakMinutes, breakSeconds;
    private int totalSessions;

    public void setWorkTime(int hours, int minutes, int seconds) {
        this.workHours = hours;
        this.workMinutes = minutes;
        this.workSeconds = seconds;
    }

    public void setBreakTime(int hours, int minutes, int seconds) {
        this.breakHours = hours;
        this.breakMinutes = minutes;
        this.breakSeconds = seconds;
    }

    public void setTotalSessions(int totalSessions) {
        this.totalSessions = totalSessions;
    }

    public int getWorkHours() { return workHours; }
    public int getWorkMinutes() { return workMinutes; }
    public int getWorkSeconds() { return workSeconds; }
    public int getBreakHours() { return breakHours; }
    public int getBreakMinutes() { return breakMinutes; }
    public int getBreakSeconds() { return breakSeconds; }
    public int getTotalSessions() { return totalSessions; }
}