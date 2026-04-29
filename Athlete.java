class Athlete extends GymMember {

    private String sport;
    private int trainingHoursPerWeek;

    public Athlete(String name, int age, String membershipType, int membershipDays, String sport, int trainingHoursPerWeek) {
        super(name, age, membershipType, membershipDays); 
        this.sport = sport;
        this.trainingHoursPerWeek = trainingHoursPerWeek;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Sport      : " + sport);
        System.out.println("Hrs/Week   : " + trainingHoursPerWeek);
    }

}
