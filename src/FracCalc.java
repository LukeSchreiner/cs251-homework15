import java.util.Scanner;

import edu.uwm.cs251.Rational;

public class FracCalc {

	public static void main(String[] args) {
		try (Scanner s = new Scanner(System.in)) {
			while (s.hasNext()) {
				System.out.println("Type a fraction an operation (e.g. '+') and another fraction: ");
				String first = s.next();
				if (!s.hasNext()) throw new IllegalArgumentException("missing operator and second fraction");
				String operation = s.next();
				if (!s.hasNext()) throw new IllegalArgumentException("missing second fraction");
				String second = s.next();

				Rational left = Rational.fromString(first);
				Rational right = Rational.fromString(second);
				Rational result;
				switch (operation) {
				case "+":
					result = left.add(right);
					break;
				case "-":
					result = left.add(right.neg());
					break;
				case "*":
					result = left.mul(right);
					break;
				case "/":
					result = left.mul(right.inv());
					break;
				default:
					throw new IllegalArgumentException("unknown operation: " + operation);
				}
				System.out.println(result);
			}
		}

	}

}
