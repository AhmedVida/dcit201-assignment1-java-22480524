# DCIT 201 Assignment 1: Object-Oriented Programming

**Name:** Ahmed Vida  
**Student ID:** 22480524  
**Public repository:** `https://github.com/<your-GitHub-username>/dcit201-assignment1-java-22480524` (replace this placeholder after creating the public repository)

## Running the questions

Use a JDK that supports Java 16 or later (Question 3 uses pattern matching with `instanceof`). Open a terminal in the relevant question folder, compile its files, then run its test class. The folders are independent and have no package declarations.

I compiled and ran all four test programs; the output below is from those runs.

```text
cd q1-encapsulation
javac *.java
java WalletTest
```

```text
cd q2-inheritance
javac *.java
java VehicleTest
```

```text
cd q3-polymorphism
javac *.java
java PayrollTest
```

```text
cd q4-abstraction
javac *.java
java NotificationTest
```

## Question 1: Encapsulation

`MoMoWallet` keeps `balance` and `pin` private so outside code cannot silently set a balance or read a secret PIN. Deposit, withdrawal and transfer methods enforce the wallet rules before changing its state. If `balance` were public, any code could assign a negative value, create money, or bypass the daily withdrawal limit. A PIN getter would expose a credential that should only be checked internally.

Expected output:

```text
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Transfer: true
Withdrawal above balance: false
Withdrawal above daily limit: false
PIN changed: true
Invalid phone caught: Phone number must be 10 digits and start with 0.
Ama Mensah (024****567): GHS 4500.00
Kojo Asare (020****543): GHS 1000.00
```

## Question 2: Inheritance

Class hierarchy:

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

`getRegistrationNumber()` is `final`, so Java rejects an attempt in `Taxi` to override it. The compiler diagnostic is:

```text
error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    overridden method is final
```

Expected output:

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle | 20 km fare: GHS 21.00
Reg: GT-4567-25 | Capacity: 4 | A/C: Yes | 20 km fare: GHS 45.60
Reg: GC-1111-25 | Capacity: 45 | Company: CityLink | 20 km fare: GHS 50.00
Reg: GV-2222-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes | 20 km fare: GHS 90.00
```

## Question 3: Polymorphism

Compile-time polymorphism appears in the two overloaded `calculateBonus` methods: Java selects one based on whether the caller supplies the percentage argument. Run-time polymorphism appears when `Employee[]` references call the overridden `calculatePay()` and `getRole()` implementations. The actual object type determines the method body. `Employee.toString()` calls these methods, so it prints the subclass role and pay even though the variable is typed as `Employee`.

Expected output:

```text
E001 | Ama Mensah | Salaried | GHS 5000.00
Ama Mensah is paid a fixed amount.
E002 | Kojo Asare | Hourly | GHS 4375.00
Kojo Asare worked 170.0 hours.
E003 | Efua Boateng | Commission | GHS 4000.00
Efua Boateng sold GHS 20000.00.
E004 | Yaw Owusu | Intern | GHS 1200.00
Yaw Owusu is paid a fixed amount.
Total payroll: GHS 14575.00
Default bonus (Ama): GHS 500.00
Custom 15% bonus (Ama): GHS 750.00
```

## Question 4: Abstraction

Trying to write `new Notification("someone", "hello")` in `main` produces a compiler error because `Notification` is abstract:

```text
error: Notification is abstract; cannot be instantiated
```

`Notification` is an abstract class because all channels share recipient/message data and the final `send()` workflow, while each channel supplies its own behavior. `Schedulable` is an interface because it describes an optional capability that SMS and email implement; push notifications do not implement it.

Expected output:

```text
SMS to 0241234567 | Your registration is confirmed... | Cost: GHS 0.05
SMS to 0201234567 | This SMS is deliberately longe... | Cost: GHS 0.10
Email to student@example.com | Your results are available. | Cost: GHS 0.00
Push notification to tok_1234567890 | A new notice has been posted. | Cost: GHS 0.00
FAILED | Invalid recipient: not-an-email
Total cost of valid notifications: GHS 0.15
SMS scheduled for 2026-12-30 09:00 to 0241234567
SMS scheduled for 2026-12-30 09:00 to 0201234567
Email scheduled for 2026-12-30 09:00 to student@example.com
```

## AI use

I used ChatGPT to help draft and explain the Java code and README. I will review each file and make sure I can explain every line before demonstrating the work.

## Submission steps

1. Rename this folder to `dcit201-assignment1-java-22480524` if needed.
2. Create a **public** GitHub repository with that exact name, then add this folder's contents to it.
3. Commit the work in at least five clear commits. For example, commit the README and ignore file, then each question in its own commit with a message such as `Q1: add wallet validation and tests`.
4. Push the commits. Open the repository in a private/incognito browser window and confirm it is public. Update the repository link at the top of this README with the real link.
5. On the repository page, choose **Code → Download ZIP**.
6. Open the downloaded ZIP and confirm it contains `README.md` and all four question folders, then upload it to Sakai before the deadline.
