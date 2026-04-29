class CardioExercise extends Exercise {

    private double distanceKm;

    public CardioExercise(String exerciseName, int durationMinutes, double distanceKm) {
        super(exerciseName, durationMinutes);
        this.distanceKm = distanceKm;
    }

    @Override
    public void displayExercise() {
        System.out.println("-- Cardio --");
        super.displayExercise();
        System.out.println("Distance : " + distanceKm + " km");
    }
}
