public class Program
{
	public static void main(final String[] arguments) throws Exception
	{
		if (arguments.length == 0)
		{
			System.out.print("Hello World!");
			return;
		}

		Class.forName(arguments[0].trim()).getMethod("execute").invoke(null);
	}
};