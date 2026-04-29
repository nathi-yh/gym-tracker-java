class Exercise {

    protected String exerciseName;
    protected int durationMinutes;

    public Exercise(String exerciseName, int durationMinutes) {
        this.exerciseName = exerciseName;
        this.durationMinutes = durationMinutes;
    }

    public void displayExercise() {
        System.out.println("Exercise : " + exerciseName);
        System.out.println("Duration : " + durationMinutes + " mins");
    }
}
