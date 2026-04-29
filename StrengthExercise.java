class StrengthExercise extends Exercise {

    private int sets;
    private int reps;

    public StrengthExercise(String exerciseName, int durationMinutes, int sets, int reps) {
        super(exerciseName, durationMinutes);
        this.sets = sets;
        this.reps = reps;
    }

    @Override
    public void displayExercise() {
        System.out.println("-- Strength --");
        super.displayExercise();
        System.out.println("Sets     : " + sets);
        System.out.println("Reps     : " + reps);
    }
}
