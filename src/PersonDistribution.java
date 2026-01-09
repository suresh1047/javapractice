import java.util.Scanner;
import java.util.InputMismatchException;

public class PersonDistribution {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		try {
			System.out.print("Enter total persons: ");
			int totalPerson = sc.nextInt();

			System.out.print("Enter total amount: ");
			int totalAmount = sc.nextInt();

			// Validate logical input
			if (totalPerson <= 0 || totalAmount <= 0) {
				System.out.println("Error: Persons and amount must be positive numbers.");
				return;
			}

			int costMan = 3;
			int costLady = 2;
			int costChild = 1; // 0.25 * 4 = 1 (integer math)

			boolean solutionFound = false;

			// Convert totalAmount to integer math
			int adjustedAmount = totalAmount * 4;

			for (int m = 0; m <= totalPerson; m++) {
				for (int lady = 0; lady <= totalPerson - m; lady++) {

					int child = totalPerson - (m + lady);

					int totalCost = (m * costMan * 4) + (lady * costLady * 4) + (child * costChild);

					if (totalCost == adjustedAmount) {
						System.out.println("Man: " + m + ", Lady: " + lady + ", Child: " + child);
						solutionFound = true;
					}
				}
			}

			if (!solutionFound) {
				System.out.println("No valid distribution found for the given input.");
			}

		} catch (InputMismatchException e) {
			System.out.println("Error: Please enter valid integer numbers only.");
		} catch (Exception e) {
			System.out.println("Unexpected error occurred: " + e.getMessage());
		} finally {
			sc.close();
		}
	}
}
