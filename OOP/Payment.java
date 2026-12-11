public class Payment {
    private int paymentid;
    private double amount;
    private double hoursparked;
    private String paymentMethod;
    private String paymentStatus;

    public Payment(int paymentid, double amount, double hoursparked,
                   String paymentMethod, String paymentStatus) {
        this.paymentid = paymentid;
        this.amount = amount;
        this.hoursparked = hoursparked;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
    }

    public int getPaymentid() { return paymentid; }
    public double getAmount() { return amount; }
    public double getHoursparked() { return hoursparked; }
    public String getPaymentMethod() { return paymentMethod; }
    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    // Uses the vehicle's overridden hourly rate. No vehicle-type if/else is needed.
    public double calculateFee(Vehicle vehicle) {
        amount = hoursparked * vehicle.getHourlyRate();
        return amount;
    }

    // Kept for compatibility with code that already supplies a rate directly.
    public double calculateFee(double hourlyRate) {
        amount = hoursparked * hourlyRate;
        return amount;
    }

    public void processPayment() { paymentStatus = "Paid"; }

    public void applyDiscount(double discountAmount) {
        amount = Math.max(0, amount - discountAmount);
    }

    public void applyPenalty(double penaltyAmount) {
        amount += penaltyAmount;
    }
}
