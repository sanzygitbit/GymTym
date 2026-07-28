public abstract class GymMember
{
    //instance variables
    protected int id;
    protected String name;
    protected String location;
    protected String phoneNumber;
    protected String email;
    protected String gender;
    protected String DOB;
    protected String membershipStartDate;
    protected int attendance;
    protected double loyaltyPoints;
    protected boolean activeStatus;
    
    //Gym member object constructor
    public GymMember(int id, String name, String location, String phoneNumber,String email, String gender, String DOB, String membershipStartDate)
    {
        this.id = id;
        this.name =  name;
        this.location = location;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.gender = gender;
        this.DOB = DOB;
        this.membershipStartDate = membershipStartDate;
        
        attendance = 0;
        loyaltyPoints = 0.0d;
        activeStatus = false;
    }
    
    //getter methods
    public int getId() {
        return this.id;
    }
    public String getName() {
        return this.name;
    }
    public String getLocation() {
        return this.location;
    }
    public String getPhoneNumber() {
        return this.phoneNumber;
    }
    public String getEmail() {
        return this.email;
    }
    public String getGender() {
        return this.gender;
    }
    public String getDOB() {
        return this.DOB;
    }
    public String getMembershipStartDate() {
        return this.membershipStartDate;
    }
    public int getAttendance() {
        return attendance;
    }
    public double getLoyaltyPoints() {
        return loyaltyPoints;
    }
    public boolean getActiveStatus() {
        return activeStatus;
    }
    public abstract void markAttendance();
    public void activeMembership() {
        this.activeStatus = true;
    }
    public void deactiveMembership() {
        this.activeStatus = false;
    }
    public void resetMember() {
        this.activeStatus = false;
        this.attendance = 0;
        this.loyaltyPoints = 0;
    }
    public void display() {
        System.out.println("ID: "+getId() + "\n" + 
        "Name: "+ getName() + "\n" + 
        "Location: "+ getLocation() + "\n" + 
        "Phone Number: "+ getPhoneNumber() + "\n" + 
        "Email: "+ getEmail() + "\n" + 
        "Gender: "+ getGender() + "\n" + 
        "DoB: "+ getDOB() + "\n" + 
        "Membership Start Date: "+ getMembershipStartDate() + "\n" + 
        "Attendance: "+ getAttendance() + "\n" + 
        "Loyalty Points: "+ getLoyaltyPoints() + "\n" + 
        "Active Status: "+ getActiveStatus());
    }
    
}
