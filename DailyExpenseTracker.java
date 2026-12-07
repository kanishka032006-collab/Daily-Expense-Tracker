import java.util.Scanner;
import java.util.InputMismatchException;
import java.io.*;

public class DailyExpenseTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- DAILY EXPENSE TRACKER ---");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Total Expense");
            System.out.println("4. Exit");

            System.out.print("Enter Choice: ");

            try {
                choice = sc.nextInt();
                sc.nextLine();

                if (choice == 1) {

                    System.out.print("Enter Expense Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter Date: ");
                    String date = sc.nextLine();

                    if (amount <= 0) {
                        System.out.println("Enter a valid amount!");
                    } else {

                        FileWriter fw = new FileWriter("expenses.txt", true);
                        fw.write(name + "," + amount + "," + date + "\n");
                        fw.close();

                        System.out.println("Expense Added Successfully!");
                    }

                } else if (choice == 2) {

                    BufferedReader br = new BufferedReader(
                        new FileReader("expenses.txt"));

                    String line;

                    System.out.println("\n--- EXPENSE DETAILS ---");

                    while ((line = br.readLine()) != null) {
                        System.out.println(line);
                    }

                    br.close();

                } else if (choice == 3) {

                    BufferedReader br = new BufferedReader(
                        new FileReader("expenses.txt"));

                    String line;
                    double total = 0;

                    while ((line = br.readLine()) != null) {

                        String[] data = line.split(",");

                        total = total + Double.parseDouble(data[1]);
                    }

                    br.close();

                    System.out.println("Total Expense: " + total);

                } else if (choice == 4) {
                    System.out.println("Thank You!");
                } else {
                    System.out.println("Invalid Choice!");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid Input! Enter correct value.");
                sc.nextLine();
                choice = 0;

            } catch (FileNotFoundException e) {
                System.out.println("No expense records found.");
                choice = 0;

            } catch (IOException e) {
                System.out.println("File Error: " + e.getMessage());
                choice = 0;

            } catch (NumberFormatException e) {
                System.out.println("Invalid expense data in file.");
                choice = 0;
            }

        } while (choice != 4);

        sc.close();
    }
}
