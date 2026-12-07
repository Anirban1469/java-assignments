import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.IntStream;

class PolymorphicReturn
{
	public static void execute() throws IOException
	{
		int lBound = Utilities.getBound("lower"), uBound = Utilities.getBound("upper");

		while (lBound < uBound)
		{
			System.out.printf("The range [%d, %d] is invalid.\n", lBound, uBound);

			lBound = Utilities.getBound("lower");
			uBound = Utilities.getBound("upper");
		}

		final var array = IntStream.range(lBound, uBound).toArray();
		final var key = Utilities.getInt("Please enter an element to find in the range [%d, %d]: ", lBound, uBound);

		if (!(boolean) linearSearch(array, key, false))
		{
			System.out.printf("Could not find the element %d in the range [%d, %d].\n", key, lBound, uBound);
			return;
		}

		final var positions = (Integer[]) linearSearch(array, key, true);

		System.out.printf("%d was found within the range [%d, %d] consisting of:\n", key, lBound, uBound);
		System.out.println(Arrays.toString(array));
		System.out.println("at the following position" + (positions.length == 1 ? ":" : "s:"));
		System.out.println(Arrays.toString(positions));
	}

	static Object linearSearch(final int[] array, final int key, final boolean indices)
	{
		final var positions = new ArrayList<Integer>();

		for (int index = 0; index < array.length; ++index)
		{
			if (array[index] == key)
			{
				positions.add(index);
			}
		}

		return indices ? positions.toArray() : !positions.isEmpty();
	}
};