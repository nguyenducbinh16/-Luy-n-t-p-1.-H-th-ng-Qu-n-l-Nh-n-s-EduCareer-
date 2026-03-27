package lt1;

public class AdminStaff extends Staff {
    private double bonus;

    public AdminStaff(int id, String name, double baseSalary, double bonus) {
        super(id, name, baseSalary);
        this.bonus = bonus;
    }

    public double getBonus() { return bonus; }
    public void setBonus(double bonus) { this.bonus = bonus; }

    @Override
    public double calculateSalary() {
        return baseSalary + bonus;
    }
    @Override
    public String toString() {
        return super.toString() + " | Bonus: " + bonus +
                " | Tổng lương: " + calculateSalary() + " VNĐ (Nhân viên hành chính)";
    }

}
