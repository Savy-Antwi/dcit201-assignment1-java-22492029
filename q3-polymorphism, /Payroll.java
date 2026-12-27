public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }
public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }
public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }
public static String describe(Employee e) {
        if (e instanceof HourlyEmployee hourly) {
            return "Hours worked: " + hourly.getHoursWorked();
        }
        if (e instanceof CommissionEmployee seller) {
            return String.format(java.util.Locale.ROOT, "Sales: GHS %.2f", seller.getSalesTotal());
        }
        return "Fixed monthly amount";
    }
}
