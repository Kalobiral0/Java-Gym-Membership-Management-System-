// child class of GymMember 
class RegularMember extends GymMember {
    // using private access modifer
    private final int attendanceLimit;
    private boolean isEligibleForUpgrade;
    private String removalReason;
    private String referralSource;
    private String plan;
    private double price;

    // creating Constructor
    public RegularMember(int id, String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate, String referralSource) {
        // calling parent class constructor
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.attendanceLimit = 30;
        this.isEligibleForUpgrade = false;
        this.removalReason = "";
        this.referralSource = referralSource;
        this.plan = "basic";
        this.price = 6500;
    }

    // getter method
    public int getAttendanceLimit() { return attendanceLimit; }
    public boolean getIsEligibleForUpgrade() { return isEligibleForUpgrade; }
    public String getRemovalReason() { return removalReason; }
    public String getReferralSource() { return referralSource; }
    public String getPlan() { return plan; }
    public double getPrice() { return price; }


    public void markAttendance() {
        attendance++;
        loyaltyPoints += 5;
        if (attendance >= attendanceLimit) {
            isEligibleForUpgrade = true;
        }
    }

    // codes to Get plan price
    public double getPlanPrice(String plan) {
        switch (plan.toLowerCase()) {
            case "basic": return 6500;
            case "standard": return 12500;
            case "deluxe": return 18500;
            default: 
                System.out.println("Invalid plan selected.");
                return -1;
        }
    }

    // codes for plan upgrade
    public String upgradePlan(String newPlan) {
        double newPrice = getPlanPrice(newPlan);
        if (newPrice == -1) {
            return "Plan upgrade failed: Invalid plan.";
        }
        if (!isEligibleForUpgrade) {
            return "Plan upgrade failed: Member is not eligible for an upgrade.";
        }
        if (this.plan.equals(newPlan)) {
            return "Plan upgrade failed: Member is already on the selected plan.";
        }
        this.plan = newPlan;
        this.price = newPrice;
        return "Plan upgraded successfully to " + newPlan + " with price " + newPrice;
    }
    @Override
    public String getMemberType() {
        return "REGULAR MEMBER";
    }

    @Override
    public String getSpecificDetails() {
        StringBuilder sb = new StringBuilder();
        sb.append("Plan: ").append(plan).append("\n");
        sb.append("Price: ").append(price).append("\n");
        if (!removalReason.isEmpty()) {
            sb.append("Removal Reason: ").append(removalReason).append("\n");
        }
        return sb.toString();
    }

    @Override
    public void revertMember(String reason) {
        revertRegularMember(reason);
    }

    // Reverting member details
    public void revertRegularMember(String removalReason) {
        resetMember();
        this.isEligibleForUpgrade = false;
        this.plan = "basic";
        this.price = 6500;
        this.removalReason = removalReason;
    }

    // Display method
    @Override
    public void display() {
        super.display();
        System.out.println("Plan: " + plan);
        System.out.println("Price: " + price);
        if (!removalReason.isEmpty()) {
            System.out.println("Removal Reason: " + removalReason);
        }
    }
}
