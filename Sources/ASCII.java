import java.io.IOException;

/**
 * Prints <a href="https://en.wikipedia.org/wiki/ASCII">ASCII</a> values in a given range.
 *
 * @author Anirban Sarkar
 */
class ASCII
{
	public static void execute() throws IOException
	{
		int lBound = Utilities.getBound("lower"), uBound = Utilities.getBound("upper");

		while ((lBound < 0) || (lBound > uBound) || (uBound > 255))
		{
			System.out.printf("The range [%d, %d] is invalid.\n", lBound, uBound);

			lBound = Utilities.getBound("lower");
			uBound = Utilities.getBound("upper");
		}

		System.out.printf("Printing ASCII values in the range - [%d, %d]:\n", lBound, uBound);

		while (lBound < uBound)
		{
			System.out.printf("%d=%c\t%s", lBound, lBound, (++lBound % 8 == 0) ? "\n" : "");
		}
	}
};