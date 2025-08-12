package service;

import java.util.Scanner;

import com.entity.Account;
import com.scannerUtil.ScannerUtil;

public class Sbi 
{ 
	
	 Account account;
	
	public void createAccount(Account ac)
	{
		
		
		System.out.println("Enter Account No:");
		long accno= ScannerUtil.scanner.nextLong();
		ac .setAccNo(accno);
		
		System.out.println("Enter User Name:");
		String name= ScannerUtil.scanner.nextLine();
		ac.setName(name);
		
		System.out.println("Enter Mobile Number:");
		long mobno= ScannerUtil.scanner.nextLong();
//		if(pattern.matches("^[0-9]{10}$",mobno))
//		{
//			account.setMobNo(mobno);
//		}
//		else
//		{
//			System.out.println("invalid Number... Plz correct no");
//		}
		
		
		System.out.println("Enter Aadhar Number:");
		long adharno= ScannerUtil.scanner.nextLong();
		
		ac.setAdharNo(adharno);
		
		System.out.println("Gender:");
		String gender= ScannerUtil.scanner.nextLine();
		ac.setGender(gender);
		
		System.out.println("Enter Age:");
		int age = ScannerUtil.scanner.nextInt();
		ac.setAge(age);
		
		
		System.out.println("Balance:");
		double balance= ScannerUtil.scanner.nextDouble();
		ac.setBalance(balance);
	
		
	}
	
	
		
		
	
	public void display( Account ac)
	{
		System.out.println("Account Number is:"+ac.getAccNo());
		System.out.println("User Name is:"+ac.getName());
		System.out.println("User Mobile No is:"+ac.getMobNo());
		System.out.println("User Aadhar No is:"+ac.getAdharNo());
		System.out.println("Gender:"+ac.getGender());
		System.out.println("Age of User:"+ac.getAge());
		System.out.println("Balance"+ac.getBalance());
		System.out.println("Sucessfully Account Created");
		
		
	}
	
	public void depositeMoney( )
	{ 
		System.out.println("Enter Amount");
		double amount=ScannerUtil.scanner.nextDouble();
		account.setBalance(account.getBalance()+amount);
		// double total= balance +=amount;
		 System.out.println("₹" + amount + " Deposited. New balance: ₹" + account.getBalance());
	       System.out.println("==================================");
	}
	
	public void withdrawal()
	{
		System.out.println("Enter Amount");
		double amount= ScannerUtil.scanner.nextDouble();
		
		if(amount <= account.getBalance())
		{
			
			account.setBalance(account.getBalance()-amount);
			
			 System.out.println("₹" + amount + " withdrawal. New balance: ₹" + account.getBalance());
		       System.out.println("==================================");
		}
		 
		else
		     {
		      System.out.println("Insufficient Balance");
		     }
		
		}
		
	
	
	public void balanceCheck()
	{
		
		System.out.println("Current Balance:"+account.getBalance());
	}
	
}



