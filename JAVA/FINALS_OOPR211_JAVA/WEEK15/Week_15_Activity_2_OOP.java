
import java.util.Scanner;

public class Week_15_Activity_2_OOP {

    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n==========================================");
            System.out.println("       WEEK 15 - ACTIVITY 2: OOP");
            System.out.println("==========================================");
            System.out.println("1. Animal Sound Simulator");
            System.out.println("2. Area Calculator");
            System.out.println("3. Employee Pay Calculator");
            System.out.println("4. Delivery Fee Calculator");
            System.out.println("5. Student Grade Calculator");
            System.out.println("6. Vehicle Rental Billing System");
            System.out.println("7. Bank Account Withdrawal Simulator");
            System.out.println("8. Library Late Fee System");
            System.out.println("9. Online Store Checkout System");
            System.out.println("10. Campus Utility Billing System");
            System.out.println("11. Run ALL 10 Programs");
            System.out.println("0. Exit");
            System.out.print("Select a program: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    AnimalDemo.main(args);
                    break;

                case 2:
                    ShapeDemo.main(args);
                    break;

                case 3:
                    EmployeeDemo.main(args);
                    break;

                case 4:
                    DeliveryDemo.main(args);
                    break;

                case 5:
                    StudentDemo.main(args);
                    break;

                case 6:
                    RentalDemo.main(args);
                    break;

                case 7:
                    BankDemo.main(args);
                    break;

                case 8:
                    LibraryDemo.main(args);
                    break;

                case 9:
                    CheckoutDemo.main(args);
                    break;

                case 10:
                    UtilityBillingDemo.main(args);
                    break;

                case 11:
                    AnimalDemo.main(args);
                    ShapeDemo.main(args);
                    EmployeeDemo.main(args);
                    DeliveryDemo.main(args);
                    StudentDemo.main(args);
                    RentalDemo.main(args);
                    BankDemo.main(args);
                    LibraryDemo.main(args);
                    CheckoutDemo.main(args);
                    UtilityBillingDemo.main(args);
                    break;

                case 0:
                    System.out.println("Thank you! Exiting program.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}

// ==================================================
// PROGRAM 1: ANIMAL SOUND SIMULATOR
// ==================================================

abstract class Animal {

    private String name;

    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract String makeSound();
}

class Dog extends Animal {

    public Dog(String name) {
        super(name);
    }

    public String makeSound() {
        return "Bark";
    }
}

class Cat extends Animal {

    public Cat(String name) {
        super(name);
    }

    public String makeSound() {
        return "Meow";
    }
}

class AnimalDemo {

    public static void main(String[] args) {

        Scanner sc = Week_15_Activity_2_OOP.sc;

        System.out.println("\n--- ANIMAL SOUND SIMULATOR ---");

        System.out.print("Enter dog name: ");
        String dogName = sc.next();

        System.out.print("Enter cat name: ");
        String catName = sc.next();

        Animal dog = new Dog(dogName);
        Animal cat = new Cat(catName);

        System.out.println("\nRESULT:");
        System.out.println(dog.getName() + ": " + dog.makeSound());
        System.out.println(cat.getName() + ": " + cat.makeSound());
    }
}

// ==================================================
// PROGRAM 2: AREA CALCULATOR
// ==================================================

abstract class Shape {

    private String name;

    public Shape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double calculateArea();
}

class Rectangle extends Shape {

    private double length;
    private double width;

    public Rectangle(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }

    public double calculateArea() {
        return length * width;
    }
}

class Circle extends Shape {

    private double radius;

    public Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class ShapeDemo {

    public static void main(String[] args) {

        Scanner sc = Week_15_Activity_2_OOP.sc;

        System.out.println("\n--- AREA CALCULATOR ---");

        System.out.print("Enter rectangle length: ");
        double length = sc.nextDouble();

        System.out.print("Enter rectangle width: ");
        double width = sc.nextDouble();

        System.out.print("Enter circle radius: ");
        double radius = sc.nextDouble();

        Shape rectangle = new Rectangle(length, width);
        Shape circle = new Circle(radius);

        System.out.println("\nRESULT:");

        System.out.printf("Rectangle Area: %.2f%n",
                rectangle.calculateArea());

        System.out.printf("Circle Area: %.2f%n",
                circle.calculateArea());
    }
}

// ==================================================
// PROGRAM 3: EMPLOYEE PAY CALCULATOR
// ==================================================

abstract class Employee {

    private String employeeId;
    private String name;

    public Employee(String employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public abstract double calculatePay();
}

class SalariedEmployee extends Employee {

    private double fixedPay;

    public SalariedEmployee(String id, String name, double fixedPay) {
        super(id, name);
        this.fixedPay = fixedPay;
    }

    public double calculatePay() {
        return fixedPay;
    }
}

class HourlyEmployee extends Employee {

    private double hoursWorked;
    private double hourlyRate;

    public HourlyEmployee(String id, String name,
                          double hoursWorked, double hourlyRate) {
        super(id, name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    public double calculatePay() {
        return hoursWorked * hourlyRate;
    }
}

class EmployeeDemo {

    public static void main(String[] args) {

        Scanner sc = Week_15_Activity_2_OOP.sc;

        System.out.println("\n--- EMPLOYEE PAY CALCULATOR ---");

        System.out.print("Enter employee ID: ");
        String id = sc.next();

        System.out.print("Enter employee name: ");
        String name = sc.next();

        System.out.println("\n1. Salaried Employee");
        System.out.println("2. Hourly Employee");
        System.out.print("Choose employee type: ");
        int choice = sc.nextInt();

        Employee emp;

        if (choice == 1) {

            System.out.print("Enter fixed salary: ");
            double salary = sc.nextDouble();

            emp = new SalariedEmployee(id, name, salary);

        } else if (choice == 2) {

            System.out.print("Enter hours worked: ");
            double hours = sc.nextDouble();

            System.out.print("Enter hourly rate: ");
            double rate = sc.nextDouble();

            emp = new HourlyEmployee(id, name, hours, rate);

        } else {
            System.out.println("Invalid employee type.");
            return;
        }

        System.out.println("\nRESULT:");
        System.out.println("Employee ID: " + emp.getEmployeeId());
        System.out.println("Employee Name: " + emp.getName());

        System.out.printf("Total Pay: PHP %,.2f%n",
                emp.calculatePay());
    }
}

// ==================================================
// PROGRAM 4: DELIVERY FEE CALCULATOR
// ==================================================

abstract class Delivery {

    private String trackingNumber;

    public Delivery(String trackingNumber) {
        this.trackingNumber = trackingNumber;
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public abstract double calculateFee();
}

class StandardDelivery extends Delivery {

    private double baseFee;

    public StandardDelivery(String tracking, double baseFee) {
        super(tracking);
        this.baseFee = baseFee;
    }

    public double calculateFee() {
        return baseFee;
    }
}

class ExpressDelivery extends Delivery {

    private double baseFee;
    private double expressSurcharge;

    public ExpressDelivery(String tracking, double baseFee,
                           double surcharge) {
        super(tracking);
        this.baseFee = baseFee;
        this.expressSurcharge = surcharge;
    }

    public double calculateFee() {
        return baseFee + expressSurcharge;
    }
}

class DeliveryDemo {

    public static void main(String[] args) {

        Scanner sc = Week_15_Activity_2_OOP.sc;

        System.out.println("\n--- DELIVERY FEE CALCULATOR ---");

        System.out.print("Enter tracking number: ");
        String tracking = sc.next();

        System.out.print("Enter base delivery fee: ");
        double fee = sc.nextDouble();

        System.out.println("\n1. Standard Delivery");
        System.out.println("2. Express Delivery");
        System.out.print("Choose delivery type: ");
        int choice = sc.nextInt();

        Delivery delivery;

        if (choice == 1) {

            delivery = new StandardDelivery(tracking, fee);

        } else if (choice == 2) {

            System.out.print("Enter express surcharge: ");
            double surcharge = sc.nextDouble();

            delivery = new ExpressDelivery(
                    tracking, fee, surcharge);

        } else {
            System.out.println("Invalid delivery type.");
            return;
        }

        System.out.println("\nRESULT:");
        System.out.println("Tracking Number: "
                + delivery.getTrackingNumber());

        System.out.printf("Total Delivery Fee: PHP %.2f%n",
                delivery.calculateFee());
    }
}

// ==================================================
// PROGRAM 5: STUDENT GRADE CALCULATOR
// ==================================================

abstract class Student {

    private String studentId;
    private String name;

    public Student(String id, String name) {
        this.studentId = id;
        this.name = name;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public abstract double calculateGrade();
}

class LectureStudent extends Student {

    private double quizScore;
    private double examScore;

    public LectureStudent(String id, String name,
                          double quiz, double exam) {
        super(id, name);
        quizScore = quiz;
        examScore = exam;
    }

    public double calculateGrade() {
        return (quizScore * 0.40) + (examScore * 0.60);
    }
}

class LabStudent extends Student {

    private double activityScore;
    private double practicalScore;

    public LabStudent(String id, String name,
                      double activity, double practical) {
        super(id, name);
        activityScore = activity;
        practicalScore = practical;
    }

    public double calculateGrade() {
        return (activityScore * 0.50) + (practicalScore * 0.50);
    }
}

class StudentDemo {

    public static void main(String[] args) {

        Scanner sc = Week_15_Activity_2_OOP.sc;

        System.out.println("\n--- STUDENT GRADE CALCULATOR ---");

        System.out.print("Enter student ID: ");
        String id = sc.next();

        System.out.print("Enter student name: ");
        String name = sc.next();

        System.out.println("\n1. Lecture Student");
        System.out.println("2. Laboratory Student");
        System.out.print("Choose student type: ");
        int choice = sc.nextInt();

        Student student;

        if (choice == 1) {

            System.out.print("Enter quiz score: ");
            double quiz = sc.nextDouble();

            System.out.print("Enter exam score: ");
            double exam = sc.nextDouble();

            student = new LectureStudent(id, name, quiz, exam);

        } else if (choice == 2) {

            System.out.print("Enter activity score: ");
            double activity = sc.nextDouble();

            System.out.print("Enter practical score: ");
            double practical = sc.nextDouble();

            student = new LabStudent(
                    id, name, activity, practical);

        } else {
            System.out.println("Invalid student type.");
            return;
        }

        System.out.println("\nRESULT:");
        System.out.println("Student ID: " + student.getStudentId());
        System.out.println("Student Name: " + student.getName());

        System.out.printf("Final Grade: %.2f%n",
                student.calculateGrade());
    }
}

// ==================================================
// PROGRAM 6: VEHICLE RENTAL BILLING SYSTEM
// ==================================================

abstract class RentalVehicle {

    private String plateNumber;
    private int rentalDays;

    public RentalVehicle(String plateNumber, int rentalDays) {

        if (rentalDays < 1) {
            throw new IllegalArgumentException(
                    "Rental days must be at least 1.");
        }

        this.plateNumber = plateNumber;
        this.rentalDays = rentalDays;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public abstract double calculateRentalCost();
}

class Car extends RentalVehicle {

    public Car(String plate, int days) {
        super(plate, days);
    }

    public double calculateRentalCost() {
        return 1500 * getRentalDays();
    }
}

class Motorcycle extends RentalVehicle {

    public Motorcycle(String plate, int days) {
        super(plate, days);
    }

    public double calculateRentalCost() {

        double total = 600 * getRentalDays();

        if (getRentalDays() >= 3) {
            total = total * 0.90;
        }

        return total;
    }
}

class Van extends RentalVehicle {

    public Van(String plate, int days) {
        super(plate, days);
    }

    public double calculateRentalCost() {
        return (2000 * getRentalDays()) + 500;
    }
}

class RentalDemo {

    public static void main(String[] args) {

        Scanner sc = Week_15_Activity_2_OOP.sc;

        System.out.println("\n--- VEHICLE RENTAL BILLING ---");

        System.out.print("Enter plate number: ");
        String plate = sc.next();

        System.out.print("Enter rental days: ");
        int days = sc.nextInt();

        System.out.println("\n1. Car");
        System.out.println("2. Motorcycle");
        System.out.println("3. Van");
        System.out.print("Choose vehicle: ");
        int choice = sc.nextInt();

        RentalVehicle vehicle;

        if (choice == 1) {

            vehicle = new Car(plate, days);

        } else if (choice == 2) {

            vehicle = new Motorcycle(plate, days);

        } else if (choice == 3) {

            vehicle = new Van(plate, days);

        } else {
            System.out.println("Invalid vehicle type.");
            return;
        }

        System.out.println("\nRESULT:");
        System.out.println("Plate Number: " + vehicle.getPlateNumber());
        System.out.println("Rental Days: " + vehicle.getRentalDays());

        System.out.printf("Total Rental Cost: PHP %,.2f%n",
                vehicle.calculateRentalCost());
    }
}

// ==================================================
// PROGRAM 7: BANK ACCOUNT WITHDRAWAL SIMULATOR
// ==================================================

abstract class BankAccount {

    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double balance) {

        if (balance < 0) {
            throw new IllegalArgumentException(
                    "Balance cannot be negative.");
        }

        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    protected boolean debit(double amount) {

        if (amount <= 0 || amount > balance) {
            return false;
        }

        balance = balance - amount;
        return true;
    }

    public abstract boolean withdraw(double amount);
}

class SavingsAccount extends BankAccount {

    public SavingsAccount(String account, double balance) {
        super(account, balance);
    }

    public boolean withdraw(double amount) {

        if (amount <= 0 ||
                getBalance() - amount < 500) {
            return false;
        }

        return debit(amount);
    }
}

class CheckingAccount extends BankAccount {

    public CheckingAccount(String account, double balance) {
        super(account, balance);
    }

    public boolean withdraw(double amount) {

        if (amount <= 0) {
            return false;
        }

        return debit(amount + 20);
    }
}

class BankDemo {

    public static void main(String[] args) {

        Scanner sc = Week_15_Activity_2_OOP.sc;

        System.out.println("\n--- BANK WITHDRAWAL SIMULATOR ---");

        System.out.print("Enter account number: ");
        String account = sc.next();

        System.out.print("Enter opening balance: ");
        double balance = sc.nextDouble();

        System.out.println("\n1. Savings Account");
        System.out.println("2. Checking Account");
        System.out.print("Choose account type: ");
        int choice = sc.nextInt();

        BankAccount bank;

        if (choice == 1) {

            bank = new SavingsAccount(account, balance);

        } else if (choice == 2) {

            bank = new CheckingAccount(account, balance);

        } else {
            System.out.println("Invalid account type.");
            return;
        }

        System.out.print("Enter withdrawal amount: ");
        double amount = sc.nextDouble();

        boolean success = bank.withdraw(amount);

        System.out.println("\nRESULT:");
        System.out.println("Account Number: " + bank.getAccountNumber());

        if (success) {
            System.out.println("Withdrawal successful!");
        } else {
            System.out.println("Withdrawal rejected!");
        }

        System.out.printf("Remaining Balance: PHP %,.2f%n",
                bank.getBalance());
    }
}

// ==================================================
// PROGRAM 8: LIBRARY LATE FEE SYSTEM
// ==================================================

abstract class LibraryItem {

    private String itemId;
    private String title;
    private int daysOverdue;

    public LibraryItem(String id, String title, int days) {

        if (days < 0) {
            throw new IllegalArgumentException(
                    "Days overdue cannot be negative.");
        }

        this.itemId = id;
        this.title = title;
        this.daysOverdue = days;
    }

    public String getItemId() {
        return itemId;
    }

    public String getTitle() {
        return title;
    }

    public int getDaysOverdue() {
        return daysOverdue;
    }

    public abstract double calculateLateFee();
}

class Book extends LibraryItem {

    public Book(String id, String title, int days) {
        super(id, title, days);
    }

    public double calculateLateFee() {
        return getDaysOverdue() * 5;
    }
}

class Magazine extends LibraryItem {

    public Magazine(String id, String title, int days) {
        super(id, title, days);
    }

    public double calculateLateFee() {

        double fee = getDaysOverdue() * 3;

        if (fee > 30) {
            fee = 30;
        }

        return fee;
    }
}

class DVD extends LibraryItem {

    public DVD(String id, String title, int days) {
        super(id, title, days);
    }

    public double calculateLateFee() {
        return getDaysOverdue() * 10;
    }
}

class LibraryDemo {

    public static void main(String[] args) {

        Scanner sc = Week_15_Activity_2_OOP.sc;

        System.out.println("\n--- LIBRARY LATE FEE SYSTEM ---");

        System.out.print("Enter item ID: ");
        String id = sc.next();

        System.out.print("Enter item title: ");
        String title = sc.next();

        System.out.print("Enter days overdue: ");
        int days = sc.nextInt();

        System.out.println("\n1. Book");
        System.out.println("2. Magazine");
        System.out.println("3. DVD");
        System.out.print("Choose item type: ");
        int choice = sc.nextInt();

        LibraryItem item;

        if (choice == 1) {

            item = new Book(id, title, days);

        } else if (choice == 2) {

            item = new Magazine(id, title, days);

        } else if (choice == 3) {

            item = new DVD(id, title, days);

        } else {
            System.out.println("Invalid item type.");
            return;
        }

        System.out.println("\nRESULT:");
        System.out.println("Item ID: " + item.getItemId());
        System.out.println("Title: " + item.getTitle());
        System.out.println("Days Overdue: " + item.getDaysOverdue());

        System.out.printf("Late Fee: PHP %.2f%n",
                item.calculateLateFee());
    }
}

// ==================================================
// PROGRAM 9: ONLINE STORE CHECKOUT SYSTEM
// ==================================================

abstract class Product {

    private String name;
    private double unitPrice;
    private int quantity;

    public Product(String name, double price, int quantity) {

        if (price < 0 || quantity < 1) {
            throw new IllegalArgumentException(
                    "Invalid price or quantity.");
        }

        this.name = name;
        this.unitPrice = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getBaseSubtotal() {
        return unitPrice * quantity;
    }

    public abstract double calculateSubtotal();
}

class RegularProduct extends Product {

    public RegularProduct(String name, double price, int quantity) {
        super(name, price, quantity);
    }

    public double calculateSubtotal() {
        return getBaseSubtotal();
    }
}

class DiscountedProduct extends Product {

    private double discountPercent;

    public DiscountedProduct(String name, double price,
                             int quantity, double discount) {
        super(name, price, quantity);

        if (discount < 0 || discount > 100) {
            throw new IllegalArgumentException(
                    "Discount must be between 0 and 100.");
        }

        discountPercent = discount;
    }

    public double calculateSubtotal() {
        return getBaseSubtotal() * (1 - discountPercent / 100);
    }
}

class BundleProduct extends Product {

    public BundleProduct(String name, double price, int quantity) {
        super(name, price, quantity);
    }

    public double calculateSubtotal() {

        int groups = getQuantity() / 3;
        int remaining = getQuantity() % 3;

        int payable = (groups * 2) + remaining;

        return payable * getUnitPrice();
    }
}

class CheckoutDemo {

    public static void main(String[] args) {

        Scanner sc = Week_15_Activity_2_OOP.sc;

        System.out.println("\n--- ONLINE STORE CHECKOUT ---");

        System.out.print("Enter product name: ");
        String name = sc.next();

        System.out.print("Enter unit price: ");
        double price = sc.nextDouble();

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        System.out.println("\n1. Regular Product");
        System.out.println("2. Discounted Product");
        System.out.println("3. Bundle Product (Buy 2, Get 1 Free)");
        System.out.print("Choose product type: ");
        int choice = sc.nextInt();

        Product product;

        if (choice == 1) {

            product = new RegularProduct(name, price, quantity);

        } else if (choice == 2) {

            System.out.print("Enter discount percentage: ");
            double discount = sc.nextDouble();

            product = new DiscountedProduct(
                    name, price, quantity, discount);

        } else if (choice == 3) {

            product = new BundleProduct(name, price, quantity);

        } else {
            System.out.println("Invalid product type.");
            return;
        }

        System.out.println("\nRESULT:");
        System.out.println("Product: " + product.getName());
        System.out.println("Quantity: " + product.getQuantity());

        System.out.printf("Unit Price: PHP %.2f%n",
                product.getUnitPrice());

        System.out.printf("Subtotal: PHP %.2f%n",
                product.calculateSubtotal());
    }
}

// ==================================================
// PROGRAM 10: CAMPUS UTILITY BILLING SYSTEM
// ==================================================

abstract class UtilityAccount {

    private String accountNumber;
    private String accountHolder;

    public UtilityAccount(String account, String holder) {
        accountNumber = account;
        accountHolder = holder;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public abstract double calculateBill();
}

class ElectricityAccount extends UtilityAccount {

    private double kwhUsed;

    public ElectricityAccount(String account, String holder,
                               double usage) {
        super(account, holder);

        if (usage < 0) {
            throw new IllegalArgumentException(
                    "Usage cannot be negative.");
        }

        kwhUsed = usage;
    }

    public double calculateBill() {

        if (kwhUsed <= 100) {
            return kwhUsed * 10;
        }

        return 1000 + ((kwhUsed - 100) * 15);
    }
}

class WaterAccount extends UtilityAccount {

    private double cubicMetersUsed;

    public WaterAccount(String account, String holder,
                        double usage) {
        super(account, holder);

        if (usage < 0) {
            throw new IllegalArgumentException(
                    "Usage cannot be negative.");
        }

        cubicMetersUsed = usage;
    }

    public double calculateBill() {

        if (cubicMetersUsed <= 10) {
            return cubicMetersUsed * 20;
        }

        return 200 + ((cubicMetersUsed - 10) * 35);
    }
}

class InternetAccount extends UtilityAccount {

    private double gbUsed;

    public InternetAccount(String account, String holder,
                           double usage) {
        super(account, holder);

        if (usage < 0) {
            throw new IllegalArgumentException(
                    "Usage cannot be negative.");
        }

        gbUsed = usage;
    }

    public double calculateBill() {

        if (gbUsed <= 100) {
            return 999;
        }

        return 999 + ((gbUsed - 100) * 10);
    }
}

class UtilityBillingDemo {

    public static void main(String[] args) {

        Scanner sc = Week_15_Activity_2_OOP.sc;

        System.out.println("\n--- CAMPUS UTILITY BILLING ---");

        System.out.print("Enter account number: ");
        String account = sc.next();

        System.out.print("Enter account holder: ");
        String holder = sc.next();

        System.out.println("\n1. Electricity");
        System.out.println("2. Water");
        System.out.println("3. Internet");
        System.out.print("Choose utility type: ");
        int choice = sc.nextInt();

        UtilityAccount utility;

        if (choice == 1) {

            System.out.print("Enter kWh used: ");
            double usage = sc.nextDouble();

            utility = new ElectricityAccount(
                    account, holder, usage);

        } else if (choice == 2) {

            System.out.print("Enter cubic meters used: ");
            double usage = sc.nextDouble();

            utility = new WaterAccount(
                    account, holder, usage);

        } else if (choice == 3) {

            System.out.print("Enter GB used: ");
            double usage = sc.nextDouble();

            utility = new InternetAccount(
                    account, holder, usage);

        } else {
            System.out.println("Invalid utility type.");
            return;
        }

        System.out.println("\nRESULT:");
        System.out.println("Account Number: "
                + utility.getAccountNumber());

        System.out.println("Account Holder: "
                + utility.getAccountHolder());

        System.out.printf("Total Bill: PHP %,.2f%n",
                utility.calculateBill());
    }
}
