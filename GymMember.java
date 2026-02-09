
/**
 * Write a description of class GymMember here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public abstract class GymMember
{
    /*
    Instance variables to store the member's information.
    These are protected to allow direct access from subclasses.
     */
    protected int id;
    protected String name;
    protected String location;
    protected String phone;
    protected String email;
    protected String gender;
    protected String DOB;
    protected String membershipStartDate;
    protected int attendance;
    protected double loyaltyPoints;
    protected boolean activeStatus;
    /*
    Constructor to initialize a GymMember with the given attributes.
    Attendance is set to 0, loyalty points to 0.0, and active status to false by default.
     */

    public GymMember(int id,String name,String location,String phone,
    String email,String gender,String DOB,String membershipStartDate){
        this.id=id;
        this.name=name;
        this.location=location;
        this.phone=phone;
        this.email=email;
        this.gender=gender;
        this.DOB=DOB;
        this.membershipStartDate=membershipStartDate;
        this.attendance=0;
        this.loyaltyPoints=0.0;
        this.activeStatus=false;
    }
    //Getter method or accessor method
    public int getId(){
        return this.id;
    }

    public String getName(){
        return this.name;
    }

    public String getLocation(){
        return this.location;
    }

    public String getPhone(){
        return this.phone;
    }

    public String getEmail(){
        return this.email;
    }

    public String getGender(){
        return this.gender;
    }

    public String getDOB(){
        return this.DOB;
    }

    public String getMembershipStartDate(){
        return this.membershipStartDate;
    }

    public int getAttendance(){
        return this.attendance;
    }

    public double getLoyaltyPoints(){
        return this.loyaltyPoints;
    }

    public boolean getActiveStatus(){
        return this.activeStatus;
    }

    //Abstract method to mark attendance
    public abstract void markAttendance();

    //Method to activate membership
    public void activateMembership(){
        this.activeStatus=true;
    }

    //Method to Deactivate membership
    public void deactivateMembership(){
        if(this.activeStatus == true){
            this.activeStatus=false;
        }
        else{
            System.out.println("Member is already deactivated");
        }
    }

    //Method to reset member
    public void resetMember(){
        this.activeStatus=false;
        this.attendance=0;
        this.loyaltyPoints=0.0;
    }
    //Display Method
    public void display(){
        System.out.println("The id of gymmember is:"+id);
        System.out.println("The name of the gymmember is:"+name);
        System.out.println("The location of the gymmember is:"+location);
        System.out.println("The phone of the gymmember is:"+phone);
        System.out.println("The email of the gymmember is:"+email);
        System.out.println("The gender of the gymmember is"+gender);
        System.out.println("The DOB of the gymmember is:"+DOB);
        System.out.println("The membershipStartDate of the gymmember is"
            +membershipStartDate);
        System.out.println("The attendance of the gymmember is"+attendance);
        System.out.println("The loyaltyPoints of the gymmember is:"+loyaltyPoints);
        System.out.println("The activeStatus of the gymmember is:"+activeStatus);
    }
}
