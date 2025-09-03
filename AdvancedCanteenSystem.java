package com.codegnan.SwitchStatements;

import java.util.Scanner;

public class AdvancedCanteenSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		final int Tea_price = 10;
		final int coffie_price = 15;
		final int Burgur_price = 30;
		final int fries_price=25;
		double tax_rate= 0.05;
		
		int TeaQty = 0;
		int CoffieQty = 0;
		int BurgurQty = 0;
		int FriesQty = 0;
		
		int choice;
		do {
		System.out.println("=============Welcome to Canteen=========");
		System.out.println("==========View menu & OrderItems========");
		System.out.println("================View Bill===============");
		System.out.println("=============Checkout & Exit============");
		
		System.out.println("Enter your choice:");
		choice = sc.nextInt();
		switch(choice) {
		case 1:
			System.out.println("Menu>>>📋📋📋");
			System.out.println("1.Tea(☕) - "+Tea_price);
			System.out.println("2.Coffie(♨️) - "+coffie_price);
			System.out.println("3.Burgur(🍔) - "+Burgur_price);
			System.out.println("4.Fries(🍟) - "+fries_price);
		
			System.out.println("order items from [1-4]");
			int items = sc.nextInt();
			System.out.println("Enter Quantity:");
			int Quantity = sc.nextInt();
			if (Quantity<=0) {
				System.out.println("!!!Enter Quantity more than 0");
				break;
			}
			switch(items) {
			case 1:
				TeaQty += Quantity;
				System.out.println("✅ "+Quantity+"Tea(s) Added");
				break;
			case 2:
				CoffieQty += Quantity;
				System.out.println("✅ "+Quantity+"Coffie(s) Added");
				break;
			case 3:
				BurgurQty += Quantity;
				System.out.println("✅ "+Quantity+"Burgur(s) Added");
				break;
			case 4:
				FriesQty += Quantity;
				System.out.println("✅ "+Quantity+"Frie(s) Added");
				break;
			}
			break;
			
		case 2:
			int teacost = TeaQty*Tea_price;
			int coffiecost = CoffieQty*coffie_price;
			int burgurcost = BurgurQty*Burgur_price;
			int friescost = FriesQty*fries_price;
			
			int subtotal = teacost+coffiecost+burgurcost+friescost;
			double Tax = tax_rate*subtotal;
			double Total = subtotal+Tax;
			
			System.out.println("==========BILL=============");
			if(TeaQty>0) System.out.println("Tea X"+TeaQty+"="+teacost);
			if(CoffieQty>0) System.out.println("Tea X"+CoffieQty+"="+coffiecost);
			if(BurgurQty>0) System.out.println("Tea X"+BurgurQty+"="+burgurcost);
			if(FriesQty>0) System.out.println("Tea X"+FriesQty+"="+friescost);
			
			System.out.println("---------------------");
			System.out.println("Subtotal = $"+ subtotal);
			System.out.printf("Tax (5%%): ₹%.2f%n", Tax);
			System.out.printf("Grand Total: ₹%.2f%n", Total);
			System.out.println("----------------------");
			break;
			
		case 3:
			System.out.println("Thankyou for Visiting Canteen,Have a Nice day.");
			break;
		
		default:
			System.out.println("!Invalid choice ,Please enter in[1-3]");
		}
	}while(choice!=4);
	sc.close();
	}
}
