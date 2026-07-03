public class Budget {

    private String month; // format: "2026-07"
    private double limit;
    private double spent;

    public Budget(String month, double limit) {
        this.month = month;
        this.limit = limit;
        this.spent = 0;
    }

    public String getMonth() {
        return month;
    }

    public double getLimit() {
        return limit;
    }

    public double getSpent() {
        return spent;
    }

    public void addExpense(double amount) {
        // only count expenses (negative values)
        if (amount < 0) {
            spent += Math.abs(amount);
        }
    }

    public double getRemaining() {
        return limit - spent;
    }

    public boolean isOverBudget() {
        return spent > limit;
    }

    public boolean isWarningZone() {
        return spent >= limit * 0.8 && spent <= limit;
    }

    @Override
    public String toString() {
        return "Month: " + month +
                " | Limit: " + limit +
                " | Spent: " + spent +
                " | Remaining: " + getRemaining();
    }
}