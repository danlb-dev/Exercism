public class SalaryCalculator {
    public double salaryMultiplier(int daysSkipped) {
        double salMultiplier = daysSkipped >= 5 ? 0.85 : 1.00;
        return salMultiplier;
    }

    public int bonusMultiplier(int productsSold) {
        int bonusMult = productsSold >= 20 ? 13 : 10;
        return bonusMult;
    }

    public double bonusForProductsSold(int productsSold) {
        int multiplier = this.bonusMultiplier(productsSold);
        double bonus = multiplier * productsSold;
        return bonus;
    }

    public double finalSalary(int daysSkipped, int productsSold) {
        double salMult = this.salaryMultiplier(daysSkipped);
        double bonusMult = this.bonusMultiplier(productsSold);
        double finalSal = salMult*1000 + bonusMult*productsSold;
        return (finalSal < 2000 ? finalSal : 2000.00);
    }
}