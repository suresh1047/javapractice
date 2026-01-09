package basci_part1;

import java.util.Scanner;

public class SumOfDigit {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

		// Prompt the user to input an integer
		System.out.println("Enter the integer: ");
		// Read the integer from the user
		long digit = sc.nextLong();
		// Calculate and display the sum of the digits
		System.out.println("Sum of digit is: "+ sumDigits(digit));
	}

	public static int sumDigits(long n) {

		// Calculate the sum of the digits
		int sum = 0;
		while(n!=0) {
			sum += n%10;
			n /= 10;
		}

		return sum;
	}

}
