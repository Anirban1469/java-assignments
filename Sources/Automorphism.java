import java.io.IOException;

/**
 * A number is called Automorphic only if its square ends in the same digits as the number itself.
 * e.g. 5 (5² = 25, which ends with 5)
 */
class Automorphism
{
	static boolean check(final int value)
	{
		final int square = value * value;

		return (value == 0) || (square % Math.pow(10, (int) Math.log10(value) + 1)) == Math.abs(value);
	}

	public static void execute() throws IOException
	{
		final int value = Utilities.getInt("Please enter a number: ");

		System.out.printf("The number %d is%sautomorphic.\n", value, simpleCheck(value) ? " " : " not ");
	}

	static boolean simpleCheck(int value)
	{
		int square = value * value;

		if (value == 0)
		{
			return true;
		}

		int leastSignificantDigit = value % 10;

		while (value != 0)
		{
			if (leastSignificantDigit != (square % 10))
			{
				return false;
			}

			square /= 10;
			value /= 10;
		}

		return true;
	}
};