
import java.util.Locale;

public class PayrollTest {
public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akua Osei", "S01", 4500),
            new HourlyEmployee("Kojo Mensah", "S02", 20, 170),
            new CommissionEmployee("Esi Addo", "S03", 2000, 10000, 0.05),
            new Intern("Yaw Asare", "S04")
        };
        for (Employee e : staff) {
            System.out.println(e + " | " + Payroll.describe(e));
        }
        double total = Payroll.totalPayroll(staff);
        double standard = Payroll.calculateBonus(staff[1]);
        double custom = Payroll.calculateBonus(staff[1], 15);
        if (total != 11700 || standard != 350 || custom != 525) {
            throw new AssertionError("Unexpected payroll or bonus");
        }
        System.out.printf(Locale.ROOT, "Total payroll: GHS %.2f%n", total);
        System.out.printf(Locale.ROOT, "S02 bonus (10%%): GHS %.2f%n", standard);
        System.out.printf(Locale.ROOT, "S02 bonus (15%%): GHS %.2f%n", custom);
    }
}
