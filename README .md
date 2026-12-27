# DCIT 201 · Assignment 1 · Java study reference

**AI use**  I used ChatGPT to organize this README by question, draft the run instructions and include the output from each test. ChatGPT also explained the concepts, adapted my wallet code, generated the remaining implementations and tests, and ran the examples. The assignment permits AI for explanations only. Use these examples for study and write your own submission.

**Nana Antwi Gyasi** · Student ID **22492029**  
[Public repository](https://github.com/Savy-Antwi/dcit201-assignment1-java-22492029)

## Running the tests

Use JDK 17 or later and start each command block in the repository root. The commands follow the assignment brief. Each folder compiles independently.

## Question 1 · Encapsulation — Mobile money wallet

```sh
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output

```text
PASS  New wallet
PASS  Deposit 6000
PASS  Reject zero and negative deposits
PASS  Reject wrong PIN
PASS  Reject zero and negative withdrawals
PASS  Reject insufficient funds
PASS  Withdraw 1000
PASS  Reject null and self transfers
PASS  Reject transfer with wrong PIN
PASS  Transfer 200
PASS  Transfer counts towards daily limit
PASS  Reject incorrect old PIN and invalid new PIN
PASS  Change PIN and reject old PIN
PASS  Reach exactly 5000 using new PIN
PASS  Reject transfer above limit
PASS  Final balances and transaction counts
Invalid phone caught: Expected 10 digits starting with 0
Invalid PIN caught: Expected a four-digit PIN
Ama Mensah (024****567): GHS 1000.00
Kofi Boateng (020****890): GHS 200.00
```

### In your README

A public `setBalance()` would let a caller replace the balance without a deposit or withdrawal. A public balance field would allow the same shortcut, including setting a negative balance or taking money without a PIN check. That would leave the transaction count and daily withdrawal total out of sync.

A `getPin()` method would expose the secret used to authorize withdrawals. The wallet can check a supplied PIN internally without revealing the stored PIN.

## Question 2 · Inheritance — Campus transport

```sh
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output

```text
Trotro | Reg: GR-1234-24 | Capacity: 15 | Route: Legon to Circle | 20 km: GHS 20.00
Taxi | Reg: GT-2345-24 | Capacity: 4 | A/C: Yes | 20 km: GHS 48.00
Taxi | Reg: GT-2346-24 | Capacity: 4 | A/C: No | 20 km: GHS 40.00
IntercityBus | Reg: AS-3456-24 | Capacity: 50 | Company: Campus Express | 20 km: GHS 50.00
VipBus | Reg: AS-4567-24 | Capacity: 35 | Company: Campus Express | Wi-Fi: Yes | 20 km: GHS 75.00
```

### In your README

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

**Override error**

```text
Taxi.java:20: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "Taxi"; }
                  ^
  overridden method is final
1 error
```

`Vehicle` declares `getRegistrationNumber()` as final. A taxi inherits that method and can call it, but the compiler rejects a replacement. This keeps the registration number consistent even when a subclass customizes its fare.

## Question 3 · Polymorphism — Staff payroll

```sh
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output

```text
S01 | Akua Osei | Salaried | GHS 4500.00 | Fixed monthly amount
S02 | Kojo Mensah | Hourly | GHS 3500.00 | Hours worked: 170.0
S03 | Esi Addo | Commission | GHS 2500.00 | Sales: GHS 10000.00
S04 | Yaw Asare | Intern | GHS 1200.00 | Fixed monthly amount
Total payroll: GHS 11700.00
S02 bonus (10%): GHS 350.00
S02 bonus (15%): GHS 525.00
```

### In your README

Commission rates use decimals (0.05 means 5%). Bonus percentages use whole percentages (15 means 15%).

**Compile time.** Java selects between the two overloaded `Payroll.calculateBonus()` methods using the arguments at the call site. Passing only an employee selects the default 10% bonus. Passing an employee and a percentage selects the second overload.

**Run time.** An `Employee[]` can hold several types of employee. Each element still refers to its original object. When `Employee.toString()` calls `getRole()` and `calculatePay()`, Java uses the most specific implementation available for that object. An intern therefore prints the role Intern while using the inherited pay calculation for the stipend.

## Question 4 · Abstraction — Notifications

```sh
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output

```text
SMS | 0241234567 | Lab starts at 9 am. | GHS 0.05
Email | ama@example.org | Your results are available. | GHS 0.00
Push | tok_12345678 | New course material | GHS 0.00
SMS failed: invalid recipient 123
Email failed: invalid recipient ama.test@example
Push failed: invalid recipient tok_short
SMS | 0204567890 | The programming lab has moved ... | GHS 0.10
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-12 08:00
Email to ama@example.org scheduled for 2027-01-12 08:00
SMS to 0204567890 scheduled for 2027-01-12 08:00
```

### In your README

**Instantiation error**

```text
NotificationTest.java:4: error: Notification is abstract; cannot be instantiated
        new Notification("0241234567", "Test");
        ^
1 error
```

Java cannot instantiate `Notification` because it is abstract. It stores the recipient and message, but a concrete channel must supply `getChannel()`, `isValidRecipient()` and `getCost()`.

`Schedulable` describes an optional ability. SMS and email implement `schedule()`. Push notifications share the same notification data but do not need to support scheduling.

