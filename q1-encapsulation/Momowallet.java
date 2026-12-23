public class Momowallet { 
private String ownerName;
private final String phoneNumber;
private String pin;
private double balance;
private double withdrawnToday;
private int transactionCount;
public static final double DAILY_LIMIT = 5000.0;

public Momowallet(String ownerName, String phoneNumber, String pin) {
   if(phoneNumber == null || phoneNumber.length() != 10 || !phoneNumber.matches("0[0-9]{9}")) {
        throw new IllegalArgumentException("Invalid phone number. It must be a 10 digit number.");
    }
    if(pin == null || pin.length() != 4 || !pin.matches("[0-9]{4}")) {
        throw new IllegalArgumentException("Invalid PIN. It must be a 4 digit number.");
    }
    this.ownerName = ownerName;
    this.phoneNumber = phoneNumber;
    this.pin = pin;
    this.balance = 0.0;
}
public boolean deposit(double amount) {
    if (amount <= 0) {
        return false;
    }
    balance += amount;
    transactionCount++;
    return true;
    }
    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin)) {
            return false;
        }
        if (amount <= 0 || amount > balance || withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }
    public boolean transfer(Momowallet to, double amount, String pin) {
        if (!this.pin.equals(pin)) {
            return false;
        }
        if (amount <= 0 || amount > balance || withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }
        balance -= amount;
        to.balance += amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }
}