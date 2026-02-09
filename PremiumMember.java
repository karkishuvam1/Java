public class PremiumMember extends GymMember
{
    //Instance Variables with private access modifiers
    private final double premiumCharge;
    private String personalTrainer;
    private boolean isFullPayment;
    private double paidAmount;
    private double discountAmount;
    /*
    Constructor to initialize PremiumMember with details.
    The default premium charge is set to 50,000 and payment is set to 0 initially.
     */
    public PremiumMember(int id,String name,String location,String phone,
    String email,String gender,String DOB,String membershipStartDate,
    String personalTrainer){
        super(id,name,location,phone,email,gender,DOB,membershipStartDate);
        this.premiumCharge=50000.0;
        this.personalTrainer=personalTrainer;
        this.paidAmount=0.0;
        this.isFullPayment=false;
        this.discountAmount=0.0;
    }
    //Accessor Method
    public double getPremiumCharge(){
        return this.premiumCharge;
    }

    public String getPersonalTrainer(){
        return this.personalTrainer;
    }

    public boolean getIsFullPayment(){
        return this.isFullPayment;
    }

    public double getPaidAmount(){
        return this.paidAmount;
    }

    public double getDiscountAmount(){
        return this.discountAmount;
    }

    public void markAttendance(){
        attendance++;
        loyaltyPoints+=10;
    }
    //Method to pay due amount
    public String payDueAmount(double amount) {
        // Validate payment amount
        if (amount <= 0) {
            return "Error: Payment amount must be positive";
        }

        // Check if payment is already complete
        if (isFullPayment) {
            return "Payment Status: Already paid in full (" + premiumCharge + ")";
        }

        // Apply the payment
        double newPaidAmount = paidAmount + amount;

        // Handle overpayment
        if (newPaidAmount > premiumCharge) {
            double overpayment = newPaidAmount - premiumCharge;
            this.paidAmount = premiumCharge;
            this.isFullPayment = true;
            return String.format(
                "Payment processed: %.2f\n" +
                "✓ Full payment completed!\n" +
                "Overpayment: %.2f will be refunded\n" +
                "You're now eligible for 10%% discount",
                amount, overpayment);
        }

        // Handle exact payment
        if (newPaidAmount == premiumCharge) {
            this.paidAmount = premiumCharge;
            this.isFullPayment = true;
            return String.format(
                "Payment processed: %.2f\n" +
                "✓ Full payment completed!\n" +
                "You're now eligible for 10% discount",
                amount);
        }

        // Handle partial payment
        this.paidAmount = newPaidAmount;
        double remaining = premiumCharge - newPaidAmount;
        return String.format(
            "Payment processed: %.2f\n" +
            "Remaining balance: %.2f\n" +
            "Pay %.2f more to qualify for discount",
            amount, remaining, remaining);
    }
    //Method to calculate discount
    public String calculateDiscount(){
        if(isFullPayment==true){
            discountAmount=0.1*premiumCharge;
            return "You got a 10% discount (" + discountAmount + ")";
        }else{
            return "You must pay full amount to get a discount";
        }
    }

    /*
    Reverts the premium member back to default state.
    Resets payment, discount, and trainer information.
    */
    public void revertPremiumMember(){
        super.resetMember();
        this.personalTrainer="";
        this.isFullPayment=false;
        this.paidAmount=0.0;
        this.discountAmount=0.0;
    }

    /*
    Displays premium member details including personal trainer,
    payment status, and discount (if applicable).
     */
    @Override
    public void display(){
        super.display();
        System.out.println("Personaltrainer is:"+personalTrainer);
        System.out.println("Paidamount is:"+paidAmount);
        System.out.println("The full payment is"+isFullPayment);
        double remainingAmount=premiumCharge-this.paidAmount;
        System.out.println("Remaining Amount is:"+remainingAmount);
        if(isFullPayment==true){
            System.out.println("Discount amount is:"+discountAmount);
        }
    }
}
