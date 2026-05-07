package com.myservice;

import java.util.Scanner;

public class Fibo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no. of terms");
		int no = sc.nextInt();   // no=5
		int a = 0, b = 1;
		System.out.println("Fibonacci Series as follows:");
		System.out.print(a);         //0 
		System.out.print(" "+b);     //1
		for(int i=1;i<=no-2;i++)
		{
			int c = a+b;          // c=2
			System.out.print(" "+c);     //2
			a=b;              //a=1
			b=c;               //b=1
		}

	}

}
