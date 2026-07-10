//PremiumMember class extends GymMember
public class PremiumMember extends GymMember {
    private final double premiumCharge = 50000;
    private String personalTrainer;
    private boolean isFullPayment;
    private double paidAmount;
    private double discountAmount;
    private int attendanceLimit;
    private boolean isEligibleForUpgrade;

    // Constructor for PremiumMember
    public PremiumMember(int id, String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate, String personalTrainer) {
        // Calling the superclass constructor
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.personalTrainer = personalTrainer;
        this.isFullPayment = false;
        this.paidAmount = 0;
        this.discountAmount = 0;
        this.attendanceLimit = 50; 
        this.isEligibleForUpgrade = false; // Initialize
    }

    //using getters method
    public String getPersonalTrainer() { return personalTrainer; }
    public double getPaidAmount() { return paidAmount; }
    public double getDiscountAmount() { return discountAmount; }
    public int getAttendanceLimit() { return attendanceLimit; } 
    public boolean getIsEligibleForUpgrade() { return isEligibleForUpgrade; } 
    public double getPremiumCharge() { return premiumCharge; } 

    @Override
    public void markAttendance() {
        attendance++;
        loyaltyPoints += 10;
        if (attendance >= attendanceLimit) {
            isEligibleForUpgrade = true;
        }
    }

    public String payDueAmount(double amount) {
        if (isFullPayment) return "Payment failed: Full payment already made.";
        if (amount <= 0) return "Payment failed: Amount must be positive."; 
        // Check if adding amount will exceed premiumCharge, considering floating point precision
        if (this.paidAmount + amount > this.premiumCharge + 0.001) { 
             return "Payment failed: Amount exceeds total charge. Remaining due: " + (this.premiumCharge - this.paidAmount);
        }
        
        paidAmount += amount;
        // Check for full payment, considering floating point precision
        if (Math.abs(paidAmount - premiumCharge) < 0.001 || paidAmount > premiumCharge) {
            paidAmount = premiumCharge; // Cap at premiumCharge to avoid exceeding due to precision issues
            isFullPayment = true;
        }
        return "Payment successful. Paid amount: " + amount + ". Total paid: " + paidAmount + ". Remaining amount: " + (premiumCharge - paidAmount);
    }

    // codes to Calculate discount
    public void calculateDiscount() {
        if (isFullPayment) {
            this.discountAmount = this.premiumCharge * 0.10; // 10% discount
            
        } else {
            this.discountAmount = 0; // No discount if not full payment
        }
    }
    

    public void revertPremiumMember() {
        resetMember();
        personalTrainer = "";
        isFullPayment = false;
        paidAmount = 0; 
        discountAmount = 0;
        isEligibleForUpgrade = false;
    }

    @Override
    public String getMemberType() {
        return "PREMIUM MEMBER";
    }

    @Override
    public String getSpecificDetails() {
        String details = "";
        details = details + "Personal Trainer: " + personalTrainer + "\n";
        details = details + "Premium Charge: " + String.format("%.2f", premiumCharge) + "\n";
        details = details + "Paid Amount: " + String.format("%.2f", paidAmount) + "\n";
        details = details + "Full Payment: " + (isFullPayment ? "Yes" : "No") + "\n";
        details = details + "Remaining Amount: " + String.format("%.2f", (premiumCharge - paidAmount)) + "\n";
        if (isFullPayment) { // Display discount only if calculated and applicable
            details = details + "Discount Amount: " + String.format("%.2f", discountAmount) + "\n";
        }
        return details;
    }

    @Override
    public void revertMember(String reason) {
        revertPremiumMember();
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Personal Trainer: " + personalTrainer);
        System.out.println("Premium Charge: " + String.format("%.2f", premiumCharge));
        System.out.println("Paid Amount: " + String.format("%.2f", paidAmount));
        System.out.println("Is Full Payment: " + (isFullPayment ? "Yes" : "No"));
        System.out.println("Remaining Amount: " + String.format("%.2f", (premiumCharge - paidAmount)));
        if (isFullPayment && discountAmount > 0) { // Display discount only if calculated and applicable
            System.out.println("Discount Amount: " + String.format("%.2f", discountAmount));
        }
    }
    
    public boolean isFullPayment() {
        return isFullPayment;
    }
}