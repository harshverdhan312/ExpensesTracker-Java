package services;

import java.time.LocalDateTime;
import java.time.Month;
import java.util.List;

import model.Expense;

public class AnalyticsService {
    
    Month currentMonth = LocalDateTime.now().getMonth();

    public Double totalCurrentMonthlyExpense(List<Expense> expenses){

        Double sumMonthly = expenses.stream()
                                    .filter(e -> e.getTimestamp().getMonth() == currentMonth)
                                    .mapToDouble(Expense::getAmount)
                                    .sum();
        return sumMonthly;
    }

}