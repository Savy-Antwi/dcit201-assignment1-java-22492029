<<<<<<< HEAD
# dcit201-assignment1-java-22492029
# Nana Antwi Gyasi .STUDENT ID: 22492029
# https://github.com/Savy-Antwi/dcit201-assignment1-java-22492029.git
# I used AI to explain how each solution to the Problem worked
#    HOW TO RUN EACH QUESTION.
=======
# DCIT 201 · Assignment 1 · Java

**Nana Antwi Gyasi** · Student ID **22492029**  
[Public repository](https://github.com/Savy-Antwi/dcit201-assignment1-java-22492029)

## Running the tests

Use JDK 17 or later and start each command block in the repository root. The commands follow the assignment brief. The programs have not yet been written or run.

## Question 1 · Encapsulation — Mobile money wallet

```sh
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output

Pending — paste the complete console output after running this test.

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

Pending — paste the complete console output after running this test.

### In your README

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

**Override error** — Pending. Temporarily override `getRegistrationNumber()` in `Taxi`, compile, paste the diagnostic here and remove the override.

`Vehicle` declares `getRegistrationNumber()` as final. A taxi inherits that method and can call it, but the compiler rejects a replacement. This keeps the registration number consistent even when a subclass customizes its fare.

## Question 3 · Polymorphism — Staff payroll

```sh
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output

Pending — paste the complete console output after running this test.

### In your README

**Compile time.** Java selects between the two overloaded `Payroll.calculateBonus()` methods using the arguments at the call site. Passing only an employee selects the default 10% bonus. Passing an employee and a percentage selects the second overload.

**Run time.** An `Employee[]` can hold several types of employee. Each element still refers to its original object. When `Employee.toString()` calls `getRole()` and `calculatePay()`, Java uses the most specific implementation available for that object. An intern therefore prints the role Intern while using the inherited pay calculation for the stipend.

## Question 4 · Abstraction — Notifications

```sh
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output

Pending — paste the complete console output after running this test.

### In your README

**Instantiation error** — Pending. Temporarily try to create a `Notification` directly in `main`, compile, paste the diagnostic here and remove the attempted instantiation.

Java cannot instantiate `Notification` because it is abstract. It stores the recipient and message, but a concrete channel must supply `getChannel()`, `isValidRecipient()` and `getCost()`.

`Schedulable` describes an optional ability. SMS and email implement `schedule()`. Push notifications share the same notification data but do not need to support scheduling.

## AI use

I used ChatGPT to organize this README, draft the run instructions and explain the object-oriented programming concepts and expected errors. No assignment source code or test output was generated in this step.
>>>>>>> 874091c2b1be31f86bc52da91f665ef7d9e593aa
