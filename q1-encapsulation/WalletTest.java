public class WalletTest {
    private static void check(String label, boolean result) {
        if (!result) throw new AssertionError(label);
        System.out.println("PASS  " + label);
    }

    public static void main(String[] args) {
        Momowallet ama = new Momowallet("Ama Mensah", "0241234567", "0123");
        Momowallet kofi = new Momowallet("Kofi Boateng", "0204567890", "4321");
        check("New wallet", ama.getBalance() == 0 && ama.getMaskedPhone().equals("024****567")
                && ama.getOwnerName().equals("Ama Mensah") && ama.getPhoneNumber().equals("0241234567"));
        check("Deposit 6000", ama.deposit(6000));
        check("Reject zero and negative deposits", !ama.deposit(0) && !ama.deposit(-1));
        check("Reject wrong PIN", !ama.withdraw(10, "0000"));
        check("Reject zero and negative withdrawals", !ama.withdraw(0, "0123") && !ama.withdraw(-1, "0123"));
        check("Reject insufficient funds", !ama.withdraw(6500, "0123"));
        check("Withdraw 1000", ama.withdraw(1000, "0123"));
        check("Reject null and self transfers", !ama.transfer(null, 10, "0123")
                && !ama.transfer(ama, 10, "0123"));
        check("Reject transfer with wrong PIN", !ama.transfer(kofi, 200, "9999"));
        check("Transfer 200", ama.transfer(kofi, 200, "0123")
                && ama.getBalance() == 4800 && kofi.getBalance() == 200);
        check("Transfer counts towards daily limit", !ama.withdraw(3801, "0123"));
        check("Reject incorrect old PIN and invalid new PIN", !ama.changePin("9999", "4567")
                && !ama.changePin("0123", "12ab"));
        check("Change PIN and reject old PIN", ama.changePin("0123", "4567") && !ama.withdraw(1, "0123"));
        check("Reach exactly 5000 using new PIN", ama.withdraw(3800, "4567"));
        check("Reject transfer above limit", !ama.transfer(kofi, 1, "4567"));
        check("Final balances and transaction counts", ama.getBalance() == 1000 && kofi.getBalance() == 200
                && ama.getTransactionCount() == 4 && kofi.getTransactionCount() == 1);
        try {
            new Momowallet("Test", "1234567890", "1234");
            throw new AssertionError("Accepted invalid phone");
        } catch (IllegalArgumentException ex) {
            System.out.println("Invalid phone caught: " + ex.getMessage());
        }
        try {
            Momowallet invalidPinWallet = new Momowallet("Test", "0241234567", "123");
            if (invalidPinWallet != null) {
                throw new AssertionError("Accepted invalid PIN");
            }
        } catch (IllegalArgumentException ex) {
            System.out.println("Invalid PIN caught: " + ex.getMessage());
        }
        System.out.println(ama);
        System.out.println(kofi);
    }
}
