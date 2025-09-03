package com.codegnan.SwitchStatements;

import java.util.Scanner;

public class ATMMachine{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	    double balance = 50000;//initial balance
	    int pin = 1234;
	    int enterdpin;
	    System.out.println("Enter your pin...");
	    enterdpin = sc.nextInt();
	    if(enterdpin != pin) {
	    		System.out.println("you Entered Wrong pin number!!!!");
	    		return;
	    }
	    int choice;
	    do {
	    System.out.println("==========================================");
	    System.out.println("===========Welocme to ATM=================");
	    System.out.println("==========1.check Balance=================");
	    System.out.println("=============2.Deposit====================");
	    System.out.println("=============3.Withdraw===================");
	    System.out.println("==============4.Exit======================");
	    System.out.println("==========================================");
	    
	    System.out.println("Enter your Choice.....");
	    
	    choice = sc.nextInt();
	    switch(choice) {
	    case 1:
	    	System.out.println("your balance :"+balance);
	    	break;
	    case 2:
	    	System.out.println("Enter your Deposit Amount:");
	    	double depositamount = sc.nextDouble();
	    	if(depositamount%100 != 0) {
	    			System.out.println("Enter multiples of 100's "+"[500,600,1000...");
	    		}else {
	    			if(depositamount<500) {
	    				System.out.println("minimum deposit amount 💰 more than 500" );
	    			}else {
	    				balance +=depositamount;
	    				System.out.println("💰💰💰 deposited"+"your updated balance:"+balance);
	    			}
	    		}
	    	break;
	    case 3 :
	    	System.out.println("Enter Withdraw amount 💰💰💰 :");
	    	double withdrawamount = sc.nextDouble();
	    	if(withdrawamount<500) {
	    		System.out.println("OOPS!!! Your minimum Withdrawl amount should be more than 💰💰💰500💰💰💰 ");
	    	}else {
	    		if(withdrawamount>balance) {
	    			System.out.println("insuff funds!!!!!");
	    		}else {
	    		if(withdrawamount%100!=0) {
	    			System.out.println("Enter multiples of 100's "+"[500,600,1000...]");
	    		}else {
	    			balance -=withdrawamount;
	    			System.out.println("💰💰💰 Withdraw "+"your updated balance:"+balance);
	    			}
	    		}
	    	}
	    	break;
	    case 4:
	    	System.out.println("Thankyou for using ATM");
	    	break;
	    	default:
	    		System.out.println("invalid choice,chosse again[1-4]");
	    	break;
	    		
	    		}
	    }while (choice !=4);
	    sc.close();
	}
}