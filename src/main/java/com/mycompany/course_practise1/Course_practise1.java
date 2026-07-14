package com.mycompany.course_practise1;

import java.util.Locale;
import java.util.Scanner;

public class Course_practise1 {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        int cntr = 0;
        int correctPin = 0000;
        while (cntr < 3) {
            System.out.print("Please Enter Your Pin: ");
            correctPin = in.nextInt();
            if (correctPin == 1234) {
                break;
            }

            cntr++;
        }
        if (cntr == 3) {
            System.out.println("Your account hasbeen locked");
        }

        double initialBalance = 2500.75;
        double totalBalance = initialBalance;

        int depCntr=0;
        int withCntr=0;
        if (correctPin == 1234) {

            int options;
            All:{
            do {

                System.out.println("\n========= ATM =========\n1.Check Balance\n2.Deposit\n3.Withdraw\n4.Show Account Status\n5.Exit");
                System.out.println("=======================");
                System.out.print("Enter One option from this menu: ");
                options = in.nextInt();
                System.out.println("\n");

                switch (options) {
                    case 1:
                        System.out.println("Your Balance= " + totalBalance);
                        break;

                    case 2:
                        System.out.print("Enter Deposite account: ");
                        int depositeMoney = in.nextInt();
                        if (depositeMoney <= 0) {
                            System.out.println("Invalid Amount");
                        }
                        totalBalance += depositeMoney;
                        depCntr++;
                        System.out.println("Your Amount Become= "+totalBalance);
                        break;

                    case 3:
                        System.out.println("Enter The Amount Do You Want Withdraw\nMust be Greater than 0 and Less than : " + totalBalance + ": ");
                        int withdrawMoney = in.nextInt();
                        if (withdrawMoney < 0 || withdrawMoney > totalBalance) {
                            System.out.println("Insufficient balance.");
                        } else {
                            totalBalance -= withdrawMoney;
                            withCntr++;
                            System.out.println("Your Amount Become= "+totalBalance);
                        }
                        break;

                    case 4:
                        if (totalBalance >= 5000) {
                            System.out.println("VIP Customer");
                        } else if (totalBalance >= 100 && totalBalance <= 4999.99) {
                            System.out.println("Regular Customer");
                        } else {
                            System.out.println("Low Balance");
                        }
                        break;

                    case 5:
                        System.out.println("Thank you for using our ATM");
                        break All;

                    default:
                        System.out.println("Invalid Option");
                        break;
                }
            } while (true);
            
            
        }
            
            System.out.println("Successful Deposite count: "+depCntr);
            System.out.println("Successful Withdrawal count: "+withCntr);
        }

    }

}
