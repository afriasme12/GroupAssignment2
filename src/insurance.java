public abstract class insurance {
    //**2a) Create attributes
    private String policyholderFullName;
    private int policyNumber;
    private static int totalPoliciesCreated = 0;
    private double premiumAmount = 0.0;

    //**2b) Create Constructors
    //**Takes string and assigns its value to policyholder attribute
    public insurance(String policyholderFullName){
        totalPoliciesCreated ++;
        this.policyNumber = totalPoliciesCreated;
        this.policyholderFullName = policyholderFullName;
    }
    //**2c) Create Getter and Setter
    //**PolicyHolder Full Name
    public String getPolicyholderFullName() {
        return policyholderFullName;
    }
    public void setPolicyholderFullName(String policyholderFullName) {
        this.policyholderFullName = policyholderFullName;
    }

    //**Policy Number
    public int getPolicyNumber() {
        return policyNumber;
    }

    //**Total Policies
    public static int getTotalPoliciesCreated(){
        return totalPoliciesCreated;
    }

    //**Premium Account
    public double getPremiumAmount() {
        return premiumAmount;
    }
    public void setPremiumAccount(double premiumAmount) {
        this.premiumAmount = premiumAmount;
    }

    //**2d) Abstract Method
    //**Takes no parameters and returns no value
    public abstract void calculatePremium();

    //**2e) Override toString Method
    @Override
    public String toString(){
        return "Policyholder Name: " + policyholderFullName + "\n" +
                "Policy Number: " + policyNumber + "\n" +
                String.format("Premium Amount: $%.2f\n", premiumAmount);
    }
}