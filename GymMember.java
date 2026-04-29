class GymMember extends Person {

    protected String membershipType;
    protected int membershipDays;

    public GymMember(String name, int age, String membershipType, int membershipDays) {
        super(name, age);   
        this.membershipType = membershipType;
        this.membershipDays = membershipDays;
    }

    @Override
    public void displayInfo() {
        super.displayInfo(); 
        System.out.println("Membership : " + membershipType);
        System.out.println("Days Left  : " + membershipDays);
    }


    public final String getMembershipType() {
        return membershipType;
    }

    public static void gymInfo() {
        System.out.println("[GymMember] Gym: FitLife Gym - Member Portal");
    }
}
