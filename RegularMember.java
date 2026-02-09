
/**
 * Write a description of class RegularMember here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class RegularMember extends GymMember
{
    private final int attendanceLimit;/* It helps to keep attendance
    constant*/
    private boolean isEligibleForUpgrade;
    private String removalReason;
    private String referralSource;
    private String plan;
    private double price;
    /*
    Constructor to initialize a RegularMember with required personal and membership details.
    Default plan is set to "basic" and price to 6500.0. Attendance limit is fixed at 30.
     */
    public RegularMember(int id,String name,String location,String phone,
    String email,String gender,String DOB,String membershipStartDate,
    String referralSource){
        super(id,name,location,phone,email,gender,DOB,membershipStartDate); //It calls the attributes of parent class
        this.referralSource=referralSource;
        this.attendanceLimit=30;
        this.isEligibleForUpgrade=false;
        this.removalReason=" ";
        this.plan="basic";
        this.price=6500.0;
    }
    //accessor methods
    public int getAttendanceLimit(){
        return this.attendanceLimit;
    }

    public boolean getIsEligibleForUpgrade(){
        return this.isEligibleForUpgrade;
    }

    public String getRemovalReason(){
        return this.removalReason;
    }

    public String getReferralSource(){
        return this.referralSource;
    }

    public String getPlan(){
        return this.plan;
    }

    public double getPrice(){
        return this.price;
    }
    //Method Overriding
    @Override
    public void markAttendance(){
        attendance++;
        loyaltyPoints+=5;
    }
    //Switch case
    public double getPlanPrice(String plan){
        switch(plan){
            case "basic":
                return 6500.0;
            case "standard":
                return 12500.0;
            case "deluxe":
                return 18500.0;
            default:
                return -1;
        }
    }
    //Method to upgrade plan
    public String upgradePlan(String newPlan){
        if(getAttendance()>=attendanceLimit){
            this.isEligibleForUpgrade=true;
        }
        else{
            return "Not eligible for upgrade";
        }
        double newPrice= getPlanPrice(newPlan);
        if(newPrice== -1){
            return "Invalid plan selected: " + newPlan;
        }
        if(plan.equalsIgnoreCase(newPlan)){ /*Equal ignore case 
            compare two string ignoring uppercase and lowercase*/
            return "You are already subscribed to this plan.";
        }
        this.plan=newPlan;
        this.price=newPrice;
        return "Plan upgraded to: " +newPlan+".";
    }
    //Method to revertregular member
    public void revertRegularMember(String removalReason){
        super.resetMember();
        this.isEligibleForUpgrade=false;
        this.plan="basic";
        this.price=6500.0;
        this.removalReason=removalReason;
    }

    /*
    Overrides the markAttendance method from GymMember.
    Increments attendance and adds 5 loyalty points per attendance.
     */
    @Override
    public void display()
    {
        super.display();
        System.out.println("Plan:"+plan);
        System.out.println("Price:"+price);
        if(!removalReason.isEmpty()){  //Checks whether string is empty
            System.out.println("Removal Reason:"+removalReason);
        }
    }
}
