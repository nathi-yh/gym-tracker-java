final class WorkoutSession {

    private String memberName;
    private String date;
    private int totalMinutes;

    public WorkoutSession(String memberName, String date, int totalMinutes) {
        this.memberName = memberName;
        this.date = date;
        this.totalMinutes = totalMinutes;
    }

    public void displaySession() {
        System.out.println("Session for : " + memberName);
        System.out.println("Date        : " + date);
        System.out.println("Total Time  : " + totalMinutes + " mins");
    }
}
