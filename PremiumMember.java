public class PremiumMember extends GymMember
{
    private final double premiumCharge;
    private String personalTrainer;
    private boolean isFullPayment;
    private double paidAmount;
    private double discountAmount;

    public PremiumMember(int id, String name, String location, String email, String phoneNumber, String gender, String DOB, String membershipStartDate, String personalTrainer) {
        super(id, name, location, email, phoneNumber, gender, DOB, membershipStartDate);
        this.personalTrainer = personalTrainer;
        premiumCharge = 50000.0D;
        paidAmount = 0;
        isFullPayment = false;
        discountAmount = 0;
    }

    public double getPremiumCharge(){
        return premiumCharge;
    }

    public String getPersonalTrainer(){
        return personalTrainer;
    }

    public boolean getIsFullPayment(){
        return isFullPayment;
    }

    public double getPaidAmount(){
        return paidAmount;
    }

    public double getDiscountAmount(){
        return discountAmount;
    }

    @Override
    public void markAttendance(){
        attendance += 1;
        loyaltyPoints += 10;
        super.activeMembership();
    }
    
    public String payDueAmount(double paidAmount){
        this.paidAmount += paidAmount;
        if (getPaidAmount() > premiumCharge){
            this.paidAmount -= paidAmount;
            return "Payment amount limit is upto 50000.";

        }
        else if (getPaidAmount() == premiumCharge){
            this.isFullPayment = true;
            return "Premium charge is fully paid.";
        }
        else{
            double remainingAmount = premiumCharge - this.paidAmount;
            this.isFullPayment = false;
            String msg = "Amount paid: " + paidAmount + "     Remaining Amount: " + remainingAmount;
            return (msg);
        }
    }

    public void calculateDiscount() {
        if (this.isFullPayment == true) {
            discountAmount = 0.1 * getPremiumCharge();
        }
        else {
            discountAmount = 0;
        }
    }

    public void revertPremiumMember(String removalReason) {
        super.resetMember();
        personalTrainer = "";
        isFullPayment = false;
        paidAmount = 0;
        discountAmount = 0;
    }

    public void display(){
        super.display();
        System.out.println("Personal Trainer: " + getPersonalTrainer() + "\n"+
            "Amount Paid: " + getPaidAmount() + "\n"+
            "Remaining Amount: " + (getPremiumCharge() - getPaidAmount()) + "\n" + 
            "Fully Paid: " + getIsFullPayment() + "\n"+
            "Discount: " + getDiscountAmount() + "\n"
        );
    }
}
