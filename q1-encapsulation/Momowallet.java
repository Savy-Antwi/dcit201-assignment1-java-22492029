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
}