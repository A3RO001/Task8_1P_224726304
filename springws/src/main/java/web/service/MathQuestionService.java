package web.service;

/**
 * Business logic to handle math questions.
 */
public class MathQuestionService {

	public static double q1Addition(String number1, String number2) {
		try {
			if (number1 == null || number2 == null || number1.trim().isEmpty() || number2.trim().isEmpty()) {
				return -1;
			}

			double n1 = Double.valueOf(number1);
			double n2 = Double.valueOf(number2);

			return n1 + n2;

		} catch (NumberFormatException e) {
			return -1;
		}
	}

	public static double q2Subtraction(String number1, String number2) {
		try {
			if (number1 == null || number2 == null || number1.trim().isEmpty() || number2.trim().isEmpty()) {
				return -1;
			}

			double n1 = Double.valueOf(number1);
			double n2 = Double.valueOf(number2);

			return n1 - n2;

		} catch (NumberFormatException e) {
			return -1;
		}
	}

	public static double q3Multiplication(String number1, String number2) {
		try {
			if (number1 == null || number2 == null || number1.trim().isEmpty() || number2.trim().isEmpty()) {
				return -1;
			}

			double n1 = Double.valueOf(number1);
			double n2 = Double.valueOf(number2);

			return n1 * n2;

		} catch (NumberFormatException e) {
			return -1;
		}
	}
}