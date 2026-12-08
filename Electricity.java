package Dec3;

import java.util.Scanner;

public class Electricity {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		String name="";
		int custId=0;
		int units=0;
		int total=0;
		
		int choice;
		
		do {
			System.out.println("=====ELECTRICITY BILL MANAGEMENT=====");
			System.out.println("1.Enter customer details:");
			System.out.println("2.Calculate electricity bill:");
			System.out.println("3.Display Customer Details:");
			System.out.println("4.Check electricity consumption category:");
			System.out.println("5.Exit");
			
			System.out.print("Enter your choice:");
			choice=sc.nextInt();
			
			switch(choice)
			{
				case 1:
					System.out.print("Enter your name:");
					name=sc.next();
					System.out.print("Enter your custid:");
					custId=sc.nextInt();
					 System.out.print("Enter the units of consumption:");
					 units=sc.nextInt();
					 System.out.println("User details entered successfully!");
					 break;
					 
				case 2:
					 System.out.println("Electricity bill is as follows:");
					 if(units<=100) {
						 total=units*5;
						 
					 }
					 else if(units<=300) {
						 total=units*12;
					 }
					 else if(units<=500) {
						 total=units*16;
					 }
					 else{
						 total=units*19;
					 }
					 System.out.println("Electricity bill="+total);
					 break;
					 
				case 3:
					 System.out.println("Name of the customer:");
					 System.out.println(name);
					 System.out.println("Customer id of customer:");
					 System.out.println(custId);
					 break;
				case 4:
					System.out.println("Units consumed  Amt/unit"  );
					System.out.println("0-100=Rs.5");
					System.out.println("101-300=Rs.12");
					System.out.println("301-500=Rs.16");
					System.out.println("Above 500=Rs.19");
					break;
				case 5:
					System.out.println("Thank you!");
					
			}
		}
			while(choice!=5);
			
		
		sc.close();
		}

	

}
