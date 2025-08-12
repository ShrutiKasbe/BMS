package com.cntroller;

import java.util.Scanner;

import com.entity.Account;
import com.scannerUtil.ScannerUtil;

import service.Sbi;


public class Test {
	public static void main(String[] args)
	{
		
		Sbi bank= new Sbi();
		
		while(true)
		{
			System.out.println("****WelCome To SBI Bank****");
			System.out.println("1.Add Account Number");
			System.out.println("2.Dispaly Account Details");
			System.out.println("3.Deposity Money");
			System.out.println("4.Withdraw Money");
			System.out.println("5.Check Balance");
			System.out.println("6.Exit");
			System.out.println("Enter your choice");
			int choice= ScannerUtil.scanner.nextInt();
			
			
			if (choice==1) {
				Account ac = new Account();
				bank.createAccount(ac);
				
			}
			else if (choice ==2) {
				bank.display(null);
			}
			
			else if(choice==3) {
				bank.depositeMoney();
			}
			else if(choice==4) {
				bank.withdrawal();
			}
			else if(choice==5) {
				bank.balanceCheck();
			}
			else {
				System.out.println("Enter a valid choice");
			}
			
			{
				
				System.out.println("Thank you for contact us !!!");
				break ;
			}
			
		
		
		
		
	}

}
}
