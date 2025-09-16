
import java.util.Scanner;

public class Problem_1 {
	public static double add(double a, double b) {
		return a + b;
	}

	public static double subtract(double a, double b) {
		return a - b;
	}

	public static double multiply(double a, double b) {
		return a * b;
	}

	public static double divide(double a, double b) {
		if (b == 0) {
			throw new ArithmeticException("Division by zero is not allowed");
		}
		return a / b;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter first number (a): ");
		double a = sc.nextDouble();
		System.out.print("Enter second number (b): ");
		double b = sc.nextDouble();
		System.out.print("Enter operation (add, sub, mul, div): ");
		String op = sc.next();

		double result = 0;
		switch (op) {
		case "add":
			result = add(a, b);
			break;
		case "sub":
			result = subtract(a, b);
			break;
		case "mul":
			result = multiply(a, b);
			break;
		case "div":
			result = divide(a, b);
			break;
		default:
			System.out.println("Invalid operation");
			return;
		}
		System.out.println("Result: " + result);
	}
}