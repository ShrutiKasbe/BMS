package com.repo;

import com.entity.*;

public class Repo {
	public static Account[] ac;
	
	private static int index=0;
	static {
		ac= new Account[100];
	}
	
}
