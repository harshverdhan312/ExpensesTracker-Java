import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.LocalDateTime;
import java.util.List;

import model.Expense;
import services.AnalyticsService;
import services.ExpenseManager;
import util.FileHandler;

public class MainApp {
    public static void main(String a[]){
        BufferedReader scan = new BufferedReader(new InputStreamReader(System.in));
        ExpenseManager manager = new ExpenseManager();
        AnalyticsService services = new AnalyticsService();

        while (true) {

            System.out.println("""
                    ----------------------------
                        EXPENSE MENU
                    ----------------------------
                    1. Add Expense
                    2. View All Expenses
                    3. View Current Monthly Expense
                    4. Exit
                    ----------------------------
                    Enter choice:
                    """);

            try {
                int menuChoice = Integer.parseInt(scan.readLine());

                switch (menuChoice) {

                    case 1:
                        System.out.println("Enter Amount:");
                        double amount = Double.parseDouble(scan.readLine());

                        System.out.println("Enter Category:");
                        String category = scan.readLine();

                        LocalDateTime timestamp = LocalDateTime.now();

                        Expense expense = new Expense(amount, category, timestamp);
                        manager.addExpense(expense);

                        FileHandler.writeExpensesToFile(
                            expense,
                            "expenses.txt"
                        );

                        System.out.println("Expense Added.");
                        break;

                    case 2:
                        System.out.println("\nAll Expenses:");
                        List<Expense> expenses = FileHandler.readExpenseFromTheFile("expenses.txt");
                        expenses.forEach(System.out::println);
                        break;

                    case 3:
                        List<Expense> expensesMontly = FileHandler.readExpenseFromTheFile("expenses.txt");
                        Double currentMonth = services.totalCurrentMonthlyExpense(expensesMontly);
                        System.out.println("Curent Month Total Spending is:" + currentMonth);
                        break;

                    case 4:
                        System.out.println("Exiting...");
                        scan.close();
                        return; // exit program

                    default:
                        System.out.println("Invalid choice");
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}