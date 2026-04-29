public class Main {
    public static void main(String[] args) {

        System.out.println("======= GYM TRACKER =======");

        System.out.println("\nGymMember");
        GymMember member = new GymMember("Nathan", 19, "Premium", 30);
        member.displayInfo();

        System.out.println("\nAthlete");
        Athlete athlete = new Athlete("Kael", 21, "Elite", 60, "Basketball", 12);
        athlete.displayInfo();

        System.out.println("\nMembership Type: " + member.getMembershipType());

        System.out.println("\nExercises");
        CardioExercise cardio = new CardioExercise("Treadmill Run", 30, 5.0);
        StrengthExercise strength = new StrengthExercise("Bench Press", 20, 4, 10);
        cardio.displayExercise();
        System.out.println();
        strength.displayExercise();

        System.out.println("\nWorkout Session");
        WorkoutSession session = new WorkoutSession("Nathan", "2026-04-28", 50);
        session.displaySession();

        System.out.println("\nGym Info");
        Person.gymInfo();
        GymMember.gymInfo();

        System.out.println("\n======= END =======");
    }
}