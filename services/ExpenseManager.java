package services;

import java.util.ArrayList;
import java.util.List;

import model.Expense;

public class ExpenseManager {
    private List <Expense> expense = new ArrayList<>();

    public void addExpense(Expense e){
        expense.add(e);
    }
    public List <Expense> getAllExpenses(){
        return expense;
    }
    @Override
    public String toString() {
        return "ExpenseManager [expense=" + expense + "]";
    }

}