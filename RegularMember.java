public class RegularMember extends GymMember
{
    private final int attendanceLimit;
    private boolean isEligibleForUpgrade;
    private String removalReason;
    private String referralSource;
    private String plan;
    private double price;
    
    public RegularMember(int id, String name, String location, String email, String phoneNumber, String gender, String DOB, String membershipStartDate ,String referralSource)
    {
        super(id, name, location, email, phoneNumber, gender, DOB, membershipStartDate);
        this.referralSource = referralSource;
        isEligibleForUpgrade = false;
        attendanceLimit = 30;
        price = 6500;
        removalReason = "";
        plan = "Basic";
    }
    
    public int getAttendanceLimit(){
        return attendanceLimit;
    }
    public boolean getIsEligibleForUpgrade() {
        return isEligibleForUpgrade;
    }
    public String getRemovalReason() {
        return removalReason;
    }
    public String getReferralSource() {
        return referralSource;
    }
    public String getPlan() {
        return plan;
    }
    public double getPrice() {
        return price;
    }
    public void markAttendance() {
        attendance += 1;
        loyaltyPoints += 5;
        super.activeMembership();
    }
    public static double getPlanPrice(String plan) {
        switch(plan.toLowerCase())
        {
            case "basic":
                return 6500;
            case "standard":
                return 12500;
            case "deluxe":
                return 18500;
            default:
                return -1;
        }
    }
    public String upgradePlan(String plan) {
        if(getAttendance() >= attendanceLimit)
        {
            isEligibleForUpgrade = true;
            
            if((getPlan().toLowerCase()).equals(plan.toLowerCase())){
                return "You cannot upgrade to the same plan.";
            }
            else if (plan.equals("Basic")){
                this.plan = "Basic";
                this.price = 6500;
                return "Select among Basic, Standard or Deluxe plan.";
            }
            else if (plan.equals("Standard")){
                this.plan = "Standard";
                this.price = 12500;
                return "Select among Basic, Standard or Deluxe plan.";
            }
            else {
                this.plan = "Deluxe";
                this.price = 18500;
                return "Upgraded to " + plan + " plan successfully.";
            }
        }
        else {
            return "Not enough attendance to upgrade plan";
        }
    }
    public void revertRegularMember(String removalReason)
    {
        super.resetMember();
        this.removalReason = removalReason;
        this.isEligibleForUpgrade = false;
        this.price = 6500;
        this.plan = "basic";
    }
    public void display() {
        super.display();
        System.out.println(
        "Plan:" +getPlan() + "\n" +
        "Price:" +getPrice());
    }
}