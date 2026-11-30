package org.example;


import java.math.BigDecimal;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {



        BankAccountManager manager = new BankAccountManager();
        SaveLoad saveLoad = new SaveLoad();
        BankData data = saveLoad.load();
        manager.importData(data);

        Scanner s = new Scanner(System.in);
        boolean running = true;


        while (running) {

            try {
                System.out.println("===BANK MENU===");
                System.out.println("1. Create an Account\n" + "2. Deposit\n" + "3. Withdraw\n" +
                        "4. Check Balance\n" + "5. Transfer\n" + "6. Exit");
                int option = s.nextInt();
                s.nextLine();
                switch (option) {
                    case 1:
                        System.out.println("Enter your ID: ");
                        int id = s.nextInt();
                        s.nextLine();
                        System.out.println("Enter your name: ");
                        String name = s.nextLine();
                        System.out.println("Enter your balance: ");
                        BigDecimal balance = s.nextBigDecimal();
                        BankAccount user = new BankAccount(id, name, balance);
                        manager.addAccount(user);
                        break;
                    case 2:
                        System.out.println("Enter your ID: ");
                        int accountId = s.nextInt();
                        System.out.println("Enter The amount you would like to deposit: ");
                        BigDecimal amount = s.nextBigDecimal();
                        manager.deposit(accountId, amount);
                        System.out.println("deposit succeeded");
                        break;
                    case 3:
                        System.out.println("Enter your ID: ");
                        int accountid = s.nextInt();
                        System.out.println("Enter The amount you would like to withdraw: ");
                        BigDecimal amounts = s.nextBigDecimal();
                        manager.withdraw(accountid, amounts);
                        System.out.println("Withdrawal succeeded");
                        break;
                    case 4:
                        System.out.println("Enter your ID: ");
                        int accId = s.nextInt();
                        System.out.println(manager.findAccount(accId));
                        break;
                    case 5:
                        System.out.println("Enter your ID: ");
                        int fromId = s.nextInt();
                        System.out.println("Enter the ID you want to transfer to: ");
                        int toId = s.nextInt();
                        System.out.println("Enter The Amount: ");
                        BigDecimal amoun = s.nextBigDecimal();
                        manager.transfer(fromId, toId, amoun);
                        System.out.println("Transfer completed");
                        break;
                    case 6:
                        saveLoad.save(manager.exportData());
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option. Please choose between 1 and 6.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Wrong Input: " + e.getMessage());
                s.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}