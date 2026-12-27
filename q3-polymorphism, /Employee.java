// Nana Antwi Gyasi | 22492029 | Question 3 | AI-assisted reference
public class Employee {
    private final String name;
    private final String staffId;
    private final double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }
 public String getName() { return name; }
    public String getStaffId() { return staffId; }
    public double calculatePay() { return monthlySalary; }
    public String getRole() { return "Salaried"; }
@Override
    public String toString() {
        return String.format(java.util.Locale.ROOT, "%s | %s | %s | GHS %.2f",
                staffId, name, getRole(), calculatePay());
    }
}
