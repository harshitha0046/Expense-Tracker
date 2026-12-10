
import java.util.Scanner;

// ABSTRACTION
abstract class Expense {

    private String date;
    private double amount;

    // CONSTRUCTOR
    Expense(String date, double amount) {
        this.date = date;
        this.amount = amount;
    }

    // GETTERS
    public String getDate() {
        return date;
    }

    public double getAmount() {
        return amount;
    }

    // ABSTRACT METHOD
    abstract void display();
}

// INHERITANCE
class FoodExpense extends Expense {

    FoodExpense(String date, double amount) {
        super(date, amount);
    }

    // METHOD OVERRIDING
    void display() {
        System.out.println(getDate() + "\tFood\t\t" + getAmount());
    }
}

class TravelExpense extends Expense {

    TravelExpense(String date, double amount) {
        super(date, amount);
    }

    // METHOD OVERRIDING
    void display() {
        System.out.println(getDate() + "\tTravel\t\t" + getAmount());
    }
}

class ShoppingExpense extends Expense {

    ShoppingExpense(String date, double amount) {
        super(date, amount);
    }

    // METHOD OVERRIDING
    void display() {
        System.out.println(getDate() + "\tShopping\t" + getAmount());
    }
}

// MAIN CLASS
public class ExpenseTracker {

    // METHOD OVERLOADING

    // Calculate total expenses
    static double calculateTotal(Expense[] expenses, int count) {

        double total = 0;

        for (int i = 0; i < count; i++) {
            total += expenses[i].getAmount();
        }

        return total;
    }

    // Calculate category-wise expenses
    static double calculateTotal(
            Expense[] expenses, int count, String category) {

        double total = 0;

        for (int i = 0; i < count; i++) {

            if (category.equalsIgnoreCase("Food")
                    && expenses[i] instanceof FoodExpense) {

                total += expenses[i].getAmount();

            } else if (category.equalsIgnoreCase("Travel")
                    && expenses[i] instanceof TravelExpense) {

                total += expenses[i].getAmount();

            } else if (category.equalsIgnoreCase("Shopping")
                    && expenses[i] instanceof ShoppingExpense) {

                total += expenses[i].getAmount();
            }
        }

        return total;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ARRAY OF OBJECTS
        Expense[] expenses = new Expense[100];

        int count = 0;
        int choice;

        do {

            System.out.println("\n===== EXPENSE TRACKER =====");

            System.out.println("1. Add Expense");
            System.out.println("2. Display Expenses");
            System.out.println("3. Calculate Total Expense");
            System.out.println("4. Calculate Category-wise Expense");
            System.out.println("5. Exit");
            System.out.println("6. Delete Expense");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // ADD EXPENSE
                case 1:

                    if (count == expenses.length) {
                        System.out.println("Expense storage is full!");
                        break;
                    }

                    System.out.println("\nSelect Expense Category");

                    System.out.println("1. Food");
                    System.out.println("2. Travel");
                    System.out.println("3. Shopping");

                    System.out.print("Enter category choice: ");
                    int category = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Date: ");
                    String date = sc.nextLine();

                    System.out.print("Enter Amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();

                    switch (category) {

                        case 1:
                            expenses[count] =
                                    new FoodExpense(date, amount);
                            count++;

                            System.out.println("Food expense added!");
                            break;

                        case 2:
                            expenses[count] =
                                    new TravelExpense(date, amount);
                            count++;

                            System.out.println("Travel expense added!");
                            break;

                        case 3:
                            expenses[count] =
                                    new ShoppingExpense(date, amount);
                            count++;

                            System.out.println("Shopping expense added!");
                            break;

                        default:
                            System.out.println("Invalid category!");
                    }

                    break;

                // DISPLAY EXPENSES
                case 2:

                    System.out.println("\nDATE\t\tCATEGORY\tAMOUNT");
                    System.out.println("--------------------------------------");

                    if (count == 0) {
                        System.out.println("No expenses recorded!");
                    }

                    for (int i = 0; i < count; i++) {

                        System.out.print((i + 1) + ". ");

                        // POLYMORPHISM
                        expenses[i].display();
                    }

                    break;

                // TOTAL EXPENSE
                case 3:

                    double total =
                            calculateTotal(expenses, count);

                    System.out.println(
                            "Total Expenses: Rs. " + total);

                    break;

                // CATEGORY-WISE EXPENSE
                case 4:

                    System.out.println("\nSelect Category");

                    System.out.println("1. Food");
                    System.out.println("2. Travel");
                    System.out.println("3. Shopping");

                    int ch = sc.nextInt();

                    String categoryName = "";

                    switch (ch) {

                        case 1:
                            categoryName = "Food";
                            break;

                        case 2:
                            categoryName = "Travel";
                            break;

                        case 3:
                            categoryName = "Shopping";
                            break;

                        default:
                            System.out.println("Invalid category!");
                    }

                    if (!categoryName.isEmpty()) {

                        double categoryTotal =
                                calculateTotal(
                                        expenses,
                                        count,
                                        categoryName
                                );

                        System.out.println(
                                categoryName +
                                " Expenses: Rs. " + categoryTotal);
                    }

                    break;

                // EXIT
                case 5:

                    System.out.println(
                            "Thank you for using  Expense Tracker!");

                    break;

                // DELETE EXPENSE
                case 6:

                    if (count == 0) {
                        System.out.println(
                                "No expenses available to delete!");
                        break;
                    }

                    System.out.println("\nExpense Details:");

                    for (int i = 0; i < count; i++) {

                        System.out.print((i + 1) + ". ");

                        expenses[i].display();
                    }

                    System.out.print(
                            "\nEnter expense number to delete: ");

                    int deleteChoice = sc.nextInt();

                    if (deleteChoice < 1 || deleteChoice > count) {

                        System.out.println(
                                "Invalid expense number!");

                    } else {

                        // SHIFT OBJECTS TO THE LEFT

                        for (int i = deleteChoice - 1;
                             i < count - 1; i++) {

                            expenses[i] = expenses[i + 1];
                        }

                        // CLEAR LAST POSITION

                        expenses[count - 1] = null;

                        count--;

                        System.out.println(
                                "Expense deleted successfully!");
                    }

                    break;

                default:

                    System.out.println("Invalid choice!");

            }

        } while (choice != 5);

        sc.close();
    }
}
