import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/**
 * Reusable utility functions.
 *
 * @author Anirban Sarkar
 */
class Utilities
{
	/**
	 * Retrieves buffered keyboard input as a {@code String} from the standard {@link InputStream}.
	 * <p>
	 * Parses an {@code Integer} from the retrieved {@code String}.
	 *
	 * @param direction The input bound of the range.
	 * @return The input bound.
	 * @throws IOException
	 */
	public static int getBound(final String direction) throws IOException
	{
		return getInt("Please input the " + direction + " bound of the range: ");
	}

	/**
	 * Retrieves buffered keyboard input as a {@code String} from the standard {@link InputStream}.
	 * <p>
	 * Parses an {@code Integer} from the retrieved {@code String}.
	 *
	 * @param prompt The {@code String} to display as a prompt for an {@code Integer} input.
	 * @param arguments Additional arguments required to display the prompt.
	 * @return The {@code Integer} input by the user.
	 * @throws IOException
	 */
	public static int getInt(final String prompt, final Object... arguments) throws IOException
	{
		System.out.printf(prompt, arguments);
		System.out.flush();

		final var keyboardInput = new BufferedReader(new InputStreamReader(System.in));

		return Integer.parseInt(keyboardInput.readLine());
	}
}