package util;

import model.Expense;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    public static void writeExpensesToFile (Expense e,String filePath){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath,true))) {
            
                String line = e.getAmount() + "," + e.getCategory() + "," + e.getTimestamp();
                
                writer.write(line);
                writer.newLine();
            
            
        } catch (IOException exception) {
            System.out.println("something went wrong....");
            exception.printStackTrace();
            
        }
    }

    public static List<Expense> readExpenseFromTheFile (String filePath){
        List <Expense> expenses = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            String line;
            while((line = reader.readLine()) != null){
                    String[] parts = line.split(",");

                    double amount = Double.parseDouble(parts[0]);
                    String category = parts[1];
                    LocalDateTime timestamp = LocalDateTime.parse(parts[2]);

                    Expense expense = new Expense(amount, category, timestamp);
                    expenses.add(expense);
            }
            
        } catch (IOException e) {
            System.out.println("something went wrong...");
            e.printStackTrace();
        }
        return expenses;
    }
}