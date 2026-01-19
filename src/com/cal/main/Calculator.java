package com.cal.main;
import java.util.Scanner;
public class Calculator {
     static double add(double a, double b)
     {
    	 return a+b;
     }
     static double subtraction(double a, double b)
     {
    	 return a-b;
     }
     static double multiply(double a, double b)
     {
    	 return a*b;
     }
     static double divide(double a, double b)
     { 
    	 if(b==0)
    	 {
    		 System.out.println("cannot divided by 0");
    		 return 0;
    	 }
    	 return a/b;
     }
	public static void main(String[] args)
	{
		Scanner sc = new Scanner (System.in);
		int choice;
		do{
			System.out.println("\n-------Calculator Menu-----------");
			System.out.println("1.ADD");
			System.out.println("2.SUBTRACTION");
			System.out.println("3.MULTIPLY");
			System.out.println("4.DIVIDE");
			System.out.println("5.EXIT");
			System.out.println("Enter your choice:");
			choice=sc.nextInt();
			
			if(choice>=1&&choice<=4) 
			{
				System.out.println("Enter a first number: ");
				double num1=sc.nextDouble();
				System.out.println("Enter a second number: ");
				double num2=sc.nextDouble();
				
				switch(choice) 
				{
				   case 1:System.out.println("Result:"+ add(num1,num2));
				   break;
				   case 2:System.out.println("Result:"+ subtraction(num1,num2));
				   break;
				   case 3:System.out.println("Result:"+ multiply(num1,num2));
				   break;
				   case 4:System.out.println("Result:"+ divide(num1,num2));
				   break;
				}
			}
			else if(choice !=5)
			{
				System.out.println("Invalid choice");
			}
		}while(choice!=5);
		     System.out.println("Calculator Closed");
		     sc.close();
		     //System.out.println("Done");
	}

}
