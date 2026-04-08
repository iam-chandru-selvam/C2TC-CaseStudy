package com.banking.app;

import com.banking.entities.*;
import com.banking.services.*;
import java.util.*;


public class BankingSystemApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankingService service = new BankingServiceImpl();
        int choice;

        do {
            System.out.println("\n===== Banking System =====");
            System.out.println("1. Add Customer");
            System.out.println("2. Add Account");
            System.out.println("3. Add Beneficiary");
            System.out.println("4. Add Transaction");
            System.out.println("5. Find Customer by ID");
            System.out.println("6. List all Accounts of specific Customer");
            System.out.println("7. List all Transactions of specific Account");
            System.out.println("8. List all Beneficiaries of specific Customer");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("\nEnter Customer Details");
                    System.out.print("Customer ID: ");
                    int cid = sc.nextInt(); sc.nextLine();
                    System.out.print("Name: ");
                    String cname = sc.nextLine();
                    System.out.print("Address: ");
                    String addr = sc.nextLine();
                    System.out.print("Contact No: ");
                    String contact = sc.nextLine();
                    service.addCustomer(new Customer(cid, cname, addr, contact));
                    break;

                case 2:
                    System.out.println("\nEnter Account Details");
                    System.out.print("Account ID: ");
                    int aid = sc.nextInt(); sc.nextLine();
                    System.out.print("Customer ID: ");
                    int acCid = sc.nextInt(); sc.nextLine();
                    System.out.print("Account Type (Saving/Current): ");
                    String type = sc.nextLine();
                    System.out.print("Balance: ");
                    double balance = sc.nextDouble(); sc.nextLine();
                    service.addAccount(new Account(aid, acCid, type, balance));
                    break;

                case 3:
                    System.out.println("\nEnter Beneficiary Details");
                    System.out.print("Customer ID: ");
                    int bCid = sc.nextInt(); sc.nextLine();
                    System.out.print("Beneficiary ID: ");
                    int bid = sc.nextInt(); sc.nextLine();
                    System.out.print("Beneficiary Name: ");
                    String bname = sc.nextLine();
                    System.out.print("Beneficiary Account No: ");
                    String bAccNo = sc.nextLine();
                    System.out.print("Bank Details: ");
                    String bankDetails = sc.nextLine();
                    service.addBeneficiary(new Beneficiary(bid, bCid, bname, bAccNo, bankDetails));
                    break;

                case 4:
                    System.out.println("\nEnter Transaction Details");
                    System.out.print("Account ID: ");
                    int tAid = sc.nextInt(); sc.nextLine();
                    System.out.print("Type (Deposit/Withdrawal): ");
                    String tType = sc.nextLine();
                    System.out.print("Amount: ");
                    double amount = sc.nextDouble(); sc.nextLine();
                    service.addTransaction(new Transaction(tAid, tType, amount));
                    break;

                case 5:
                    System.out.println("\nAll Customers:");
                    for (Customer c : service.getAllCustomers()) {
                        System.out.println("Customer ID: " + c.getCustomerID() + ", Name: " + c.getName());
                    }
                    System.out.print("Enter Customer ID to find: ");
                    int findCid = sc.nextInt(); sc.nextLine();
                    Customer found = service.findCustomerById(findCid);
                    if (found != null) {
                        System.out.println("Customer: " + found.getName());
                    } else {
                        System.out.println("Customer not found!");
                    }
                    break;

                case 6:
                    System.out.println("\nAll Accounts:");
                    for (Account a : service.getAllAccounts()) {
                        System.out.println("Account ID: " + a.getAccountID() +
                                ", Customer ID: " + a.getCustomerID() +
                                ", Balance: " + a.getBalance());
                    }
                    System.out.print("Enter Customer ID: ");
                    int listCid = sc.nextInt(); sc.nextLine();
                    List<Account> accList = service.getAccountsByCustomerId(listCid);
                    System.out.println("Accounts for Customer ID: " + listCid);
                    if (accList.isEmpty()) {
                        System.out.println("No accounts found.");
                    } else {
                        for (Account a : accList) {
                            System.out.println("Account ID: " + a.getAccountID() + ", Balance: " + a.getBalance());
                        }
                    }
                    break;

                case 7:
                    System.out.print("Enter Account ID: ");
                    int listAid = sc.nextInt(); sc.nextLine();
                    List<Transaction> txList = service.getTransactionsByAccountId(listAid);
                    System.out.println("Transactions for Account ID: " + listAid);
                    if (txList.isEmpty()) {
                        System.out.println("No transactions found.");
                    } else {
                        for (Transaction t : txList) {
                            System.out.println(t);
                        }
                    }
                    break;

                case 8:
                    System.out.println("\nAll Beneficiaries:");
                    for (Beneficiary b : service.getAllBeneficiaries()) {
                        System.out.println("Beneficiary ID: " + b.getBeneficiaryID() + ", Name: " + b.getName());
                    }
                    System.out.print("Enter Customer ID: ");
                    int listBCid = sc.nextInt(); sc.nextLine();
                    List<Beneficiary> benList = service.getBeneficiariesByCustomerId(listBCid);
                    System.out.println("Beneficiaries for Customer ID: " + listBCid);
                    if (benList.isEmpty()) {
                        System.out.println("No beneficiaries found.");
                    } else {
                        for (Beneficiary b : benList) {
                            System.out.println("Beneficiary ID: " + b.getBeneficiaryID() + ", Name: " + b.getName());
                        }
                    }
                    break;

                case 9:
                    System.out.println("Thank you! Goodbye.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 9);

        sc.close();
    }
}