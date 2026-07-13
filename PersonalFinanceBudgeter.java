import java.util.Scanner;

public class PersonalFinanceBudgeter {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // --- Step 1: Gather Profile Information ---
        System.out.println("=== Welcome to the Personal Finance Budgeter ===");

        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.print("Enter your total monthly income: $");
        double income = input.nextDouble();

        // Setting up the budget targets
        System.out.println("\n--- Set Your Spending Target Limits ---");
        System.out.print("Enter target limit for Shopping: $");
        double shoppingTarget = input.nextDouble();

        System.out.print("Enter target limit for Food/Groceries: $");
        double foodTarget = input.nextDouble();

        System.out.print("Enter target limit for Entertainment: $");
        double entertainmentTarget = input.nextDouble();

        // Variables to track actual accumulated spending
        double shoppingSpent = 0.0;
        double foodSpent = 0.0;
        double entertainmentSpent = 0.0;
        double totalSpent = 0.0;

        boolean running = true;

        // --- Step 2: Interactive Menu Loop ---
        while (running) {
            System.out.println("\n==================================");
            System.out.println("MAIN MENU");
            System.out.println("1. Add an Expense");
            System.out.println("2. View Current Budget Summary");
            System.out.println("3. Exit and Print Final Report");
            System.out.print("Choose an option (1-3): ");
            int choice = input.nextInt();

            if (choice == 1) {
                // Add an expense logic
                System.out.println("\nSelect a category for this expense:");
                System.out.println("1. Shopping");
                System.out.println("2. Food/Groceries");
                System.out.println("3. Entertainment");
                System.out.print("Category choice (1-3): ");
                int categoryChoice = input.nextInt();

                System.out.print("Enter the expense amount: $");
                double expenseAmount = input.nextDouble();

                // Process the expense based on category selection
                if (categoryChoice == 1) {
                    shoppingSpent += expenseAmount;
                    totalSpent += expenseAmount;
                    System.out.println("Successfully added $" + expenseAmount + " to Shopping.");

                    // Check if user exceeded target limit
                    if (shoppingSpent > shoppingTarget) {
                        System.out.println("WARNING: You have exceeded your Shopping target limit!");
                    }
                } else if (categoryChoice == 2) {
                    foodSpent += expenseAmount;
                    totalSpent += expenseAmount;
                    System.out.println("Successfully added $" + expenseAmount + " to Food/Groceries.");

                    if (foodSpent > foodTarget) {
                        System.out.println("WARNING: You have exceeded your Food/Groceries target limit!");
                    }
                } else if (categoryChoice == 3) {
                    entertainmentSpent += expenseAmount;
                    totalSpent += expenseAmount;
                    System.out.println("Successfully added $" + expenseAmount + " to Entertainment.");

                    if (entertainmentSpent > entertainmentTarget) {
                        System.out.println("WARNING: You have exceeded your Entertainment target limit!");
                    }
                } else {
                    System.out.println("Invalid category selection. Expense not recorded.");
                }

            } else if (choice == 2) {
                // View current running totals
                double currentRemaining = income - totalSpent;
                System.out.println("\n--- CURRENT BUDGET STATUS ---");
                System.out.println("User Profile: " + name);
                System.out.println("Total Monthly Income: $" + income);
                System.out.println("Total Money Spent So Far: $" + totalSpent);
                System.out.println("Total Remaining Balance: $" + currentRemaining);
                System.out.println("\nCategory Breakdown:");
                System.out.println("- Shopping: Spent $" + shoppingSpent + " out of your $" + shoppingTarget + " limit.");
                System.out.println("- Food/Groceries: Spent $" + foodSpent + " out of your $" + foodTarget + " limit.");
                System.out.println("- Entertainment: Spent $" + entertainmentSpent + " out of your $" + entertainmentTarget + " limit.");

            } else if (choice == 3) {
                // Exit condition
                running = false;
                System.out.println("\nExiting program...");
            } else {
                System.out.println("Invalid menu choice. Please select an option between 1 and 3.");
            }
        }

        // --- Step 3: Final Output Summary Report ---
        double finalRemaining = income - totalSpent;
        System.out.println("\n==================================");
        System.out.println("FINAL FINANCIAL REPORT FOR: " + name.toUpperCase());
        System.out.println("==================================");
        System.out.println("Starting Income: $" + income);
        System.out.println("Total Expenditure: $" + totalSpent);
        System.out.println("Final Remaining Savings: $" + finalRemaining);
        System.out.println("\nFinal Category Spending Tracker:");
        System.out.println(" Shopping: Spent $" + shoppingSpent + " / Limit: $" + shoppingTarget);
        System.out.println(" Food/Groceries: Spent $" + foodSpent + " / Limit: $" + foodTarget);
        System.out.println(" Entertainment: Spent $" + entertainmentSpent + " / Limit: $" + entertainmentTarget);
        System.out.println("\nThank you for taking control of your personal finances today!");

        input.close();
    }
}