package com.entity;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Setter
@Getter
public class Account 
{
	private long accNo;
	private String name;
	private long mobNo;
	private long adharNo;
	private String gender;
	private int age;
	private double balance;
	
//	public Account(String accNo, String name, String mobNo, 
//			String adharNo, String gender, int age, double balance) 
//	{
//		
//		this.accNo = accNo;
//		this.name = name;
//		this.mobNo = mobNo;
//		this.adharNo = adharNo;
//		this.gender = gender;
//		this.age = age;
//		this.balance = balance;
//	}
//	public String getAccNo() {
//		return accNo;
//	}
//	
//	public String getName() {
//		return name;
//	}
//	
//	public String getMobNo() {
//		return mobNo;
//	}
//	
//	public String getAdharNo() {
//		return adharNo;
//	}
//	
//	public String getGender() {
//		return gender;
//	}
//	
//	public int getAge() {
//		return age;
//	}
//	
//	public double getBalance() {
//		return balance;
//	}
//	

	
	
}
