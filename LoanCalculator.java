/**	
 * Random shit
 */

/*
 * loan calculator --- Monthly
 */

import java.util.Scanner;

public class LoanCalculator {
//	This is like a define function in python, its like a program inside a program
	static void MonthlyCalculator(double loanAmount, double loanInterest, double payPerMonth) {
//		These variables do stuff
		double total = loanAmount;
		int months = 0;
		
//		Loop to calculate until total is 0 or less than 0
		while (true) {
//			If-else to figure out if the total is less than 0
			if (total > 0) {
//				Calculates total
				total = (total - payPerMonth) + (total * loanInterest);
//				prints that show the total getting smaller and creates a new line
				System.out.printf("total -> %.2f",  total);
				System.out.println();
//				Adds 1 to months
				months++;
			} else {
//				Prints out how many months it took
				System.out.printf("total months -> %d", months);
				break;
			}
		}
	}
	
//	This is like a define function in python, its like a program inside a program
	static void WeeklyCalculator(double loanAmount, double loanInterest, double payPerWeek) {
		double total = loanAmount; // putting loanAmount in a new variable
		int days = 0; // holder for the amount of days
		
//		is a for loop until 10000 until its broken
		for (int i = 0; i < 10000; i++, days++) {
//			Checking if total is not 0 or less than 0
			if (total > 0) {
//				Basically saying that every 7 days subtract payPerWeek
				if (days % 7 == 0) {
					total = total - payPerWeek;
				}
				
//				Basically saying that every 31 days or a month add a loanInterest
				if (days % 31 == 0) {
					total = total + (total * loanInterest);
					System.out.printf("total -> %.2f", total);
					System.out.println();
				}
			} else {
//				Summarizing the months passed into an integer
				int months = Math.round(days / 31);
				days = days - (months * 31); // gets the rest of the total days
				
				System.out.printf("total months -> %d \ntotal days -> %d", months, days);
				break;
			}
		}
	}
	
	static void BiWeeklyCalculator(double loanAmount, double loanInterest, double payPerBiWeek) {
		double total = loanAmount; // Putting the loanAmount into a new variable
		int days = 0; // This variable keeps track of the days passed
		
//		This for loop is representing the days passing
		for (int i = 0; i < 10000; i++, days++) {
//			When total is > 0, it runs the days program
			if (total > 0) {
//				This if statement is for the pay bi-weekly, saying when 14 days (2 weeks) pass, do the pay
				if (days % 14 == 0) {
					total = total - payPerBiWeek;
				}
				
//				This if statement is for the interest, saying when a month passes, do the interest
				if (days % 31 == 0) {
					total = total + (total * loanInterest);
					System.out.printf("total -> %.2f \n", total); // prints out the total so it can be a visual representation of the total
				}
			} else { // when the total is <= 0 
				int months = Math.round(days / 31); // counts the months
				days = days - (months * 31); // after the months, remaining days
				
				System.out.printf("total months -> %d \ntotal days -> %d", months, days);
				break;
			}
		}
	}
	
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in); // initializes the scanner in the System.in
		
		System.out.print("Loan amount: ");
		double loan = in.nextDouble();
		
		System.out.print("Interest amount: ");
		double interest = in.nextDouble();
		
		System.out.print("Average pay: ");
		double pay = in.nextDouble();
		
		System.out.print("Is this a weekly pay or a monthly pay or biweek pay? ");
		String question1 = in.next().toLowerCase();
		
		if (question1.equals("monthly")) {
			MonthlyCalculator(loan, interest, pay);
		} else if (question1.equals("weekly")) {
			WeeklyCalculator(loan, interest, pay);
		} else if (question1.equals("biweek")) {
			BiWeeklyCalculator(loan, interest, pay);
		}
		
		in.close(); // closes the scanner, in turn closing the System.in
	}
}