import java.io.IOException;
import java.util.AbstractMap.SimpleEntry;
import java.util.ArrayDeque;
import java.util.EnumSet;
import java.util.Queue;
import java.util.Scanner;
import java.util.function.BiConsumer;
import java.util.function.Function;

/**
 * Implements a generic <a href="https://en.wikipedia.org/wiki/Binary_search_tree">Binary Search Tree</a>.
 * <p>
 * <i>Iterative implementation for usage in practical applications.</i>
 *
 * @author Anirban Sarkar
 * @param <T> A {@code class} that extends {@code Comparable}.
 * @see <a href="https://www.cs.usfca.edu/~galles/visualization/BST.html">Binary Search Tree Visualization</a>
 */
class BinarySearchTree<T extends Comparable<T>>
{
	/**
	 * Implements a generic {@code Node} of a <a href="https://en.wikipedia.org/wiki/Binary_tree">Binary Tree</a>.
	 *
	 * @param <T> A {@code class} that extends {@code Comparable}.
	 */
	static class Node<T extends Comparable<T>>
	{
		/**
		 * Specifies <a href="https://en.wikipedia.org/wiki/Depth-first_search">Depth First Search</a> node order.
		 */
		static enum Traversal
		{
			INORDER,
			POSTORDER,
			PREORDER
		};

		/**
		 * Creates a {@code new} instance of {@code Node}.
		 *
		 * @param value The value contained in the {@code Node}.
		 */
		public Node(T value)
		{
			left = null;
			right = null;
			this.value = value;
		}

		/**
		 * Adds a {@code value} as a {@code new Node} under a subtree of {@code this Node}.
		 * <p>
		 * <i>The {@code value} is used to determine the subtree where the {@code new Node} is created.</i>
		 *
		 * @param value The value contained in the {@code new Node}.
		 * @return The {@code new Node}.
		 * @throws IllegalArgumentException if the {@code value} already exists.
		 */
		public Node<T> add(T value) throws IllegalArgumentException
		{
			var node = this;

			while (true)
			{
				var order = value.compareTo(node.value);

				if (order < 0)
				{
					if (node.left == null)
					{
						return node.left = new Node<T>(value);
					}

					node = node.left;
				}
				else if (order == 0)
				{
					throw new IllegalArgumentException(value + " already exists in the binary tree.");
				}
				else
				{
					if (node.right == null)
					{
						return node.right = new Node<T>(value);
					}

					node = node.right;
				}
			}
		}

		/**
		 * Removes a {@code Node} containing the {@code value} from a subtree of {@code this Node}.
		 * <p>
		 * <i>The {@code value} is used to determine the subtree where the {@code Node} is deleted from.</i>
		 *
		 * @param value The value to be deleted, contained in an existing {@code Node}.
		 * @return The deleted {@code Node}.
		 * @throws IllegalArgumentException if the {@code value} does not exist.
		 */
		public Node<T> remove(T value) throws IllegalArgumentException
		{
			BiConsumer<Node<T>, Node<T>> exchangeValues = (first, second) ->
			{
				T v = first.value;

				first.value = second.value;
				second.value = v;
			};
			Function<Node<T>, Node<T>> minimumParent = (node) ->
			{
				while (node.left.left != null)
				{
					node = node.left;
				}
				return node;
			};
			Node<T> node = this;

			while (true)
			{
				if ((node.left == null) && (node.right == null))
				{
					throw new IllegalArgumentException(value + " does not exist in the binary tree.");
				}
				else if (node.left.value == value)
				{
					var removed = node.left;

					if ((node.left.left != null) && (node.left.right != null))
					{
						exchangeValues.accept(node.left, (node = minimumParent.apply(node.left)).left);

						continue;
					}

					node.left = (node.left.left != null) ? node.left.left : node.left.right;

					return removed;
				}
				else if (node.right.value == value)
				{
					var removed = node.right;

					if ((node.right.left != null) && (node.right.right != null))
					{
						exchangeValues.accept(node.right, (node = minimumParent.apply(node.right)).left);

						continue;
					}

					node.right = (node.right.left != null) ? node.right.left : node.right.right;

					return removed;
				}

				node = (value.compareTo(this.value) < 0) ? node.left : node.right;
			}
		}

		Node<T> left, right;
		T value;
	};

	/**
	 * Creates a {@code new} instance of {@code BinarySearchTree}.
	 *
	 * @param value The value contained in the root {@code Node}.
	 */
	public BinarySearchTree(T value)
	{
		root = new Node<T>(value);
	}

	/**
	 * Adds a {@code value} as a {@code new Node} in {@code this BinarySearchTree}.
	 * <p>
	 * <i>The {@code value} is used to determine the subtree where the {@code new Node} is created.</i>
	 *
	 * @param value The value contained in the {@code new Node}.
	 * @return The {@code new Node}.
	 * @throws IllegalArgumentException if the {@code value} already exists.
	 */
	public Node<T> add(T value) throws IllegalArgumentException
	{
		if (root == null)
		{
			root = new Node<T>(value);
			return root;
		}
		else if (root.value != value)
		{
			return root.add(value);
		}

		throw new IllegalArgumentException(value + " already exists in the binary tree.");
	}

	@SuppressWarnings("unchecked")
	public static void execute() throws IOException
	{
		class Program
		{
			void menu(Scanner s, String type)
			{
				System.out.println("-".repeat(83));

				while (true)
				{
					System.out.println("Please input the leading identifier(s) to perform any operation from the following:");
					System.out.println();
					System.out.println("""
										0: Abort.
										1: Add a value to the Binary Search Tree.
										2: Remove a value from the Binary Search Tree.
										?: Traverse the Binary Search Tree using Breadth First Search:
										4: Traverse the Binary Search Tree using Depth First Search:
										 A: In-order.
										 B: Post-order.
										 C: Pre-order.
										""");

					var input = s.next();

					switch (input)
					{
						case "0":
							return;
						case "1":
						case "2":
							try
							{
								operate(Integer.parseInt(input), s, type);
							}
							catch (IllegalArgumentException e)
							{
								System.err.print(e.getMessage());
							}
							break;
						case "4A":
						case "4B":
						case "4C":
							var traversal = Node.Traversal.values()[input.compareTo("4A")];

							System.out.println();
							System.out.println(traversal + " traversal: " + tree.traverse(traversal).toString());
							break;
						default:
							continue;
					}

					System.out.println("-".repeat(83));
				}
			}

			Object operate(int id, Scanner s, String type)
			{
				while (true)
				{
					if (id != 0)
					{
						System.out.print("Please enter" + ((type == "Integer") ? " an " : " a "));
						System.out.print(type.toLowerCase() + " value: ");
					}

					switch (type)
					{
						case "Boolean":
							return (id == 0)	? new BinarySearchTree<Boolean>(null)
												: (id == 1) ? ((BinarySearchTree<Boolean>) tree).add(s.nextBoolean())
															: ((BinarySearchTree<Boolean>) tree).remove(s.nextBoolean());
						case "Byte":
							return (id == 0)	? new BinarySearchTree<Byte>(null)
												: (id == 1) ? ((BinarySearchTree<Byte>) tree).add(s.nextByte())
															: ((BinarySearchTree<Byte>) tree).remove(s.nextByte());
						case "Character":
							return (id == 0)	? new BinarySearchTree<Character>(null)
												: (id == 1) ? ((BinarySearchTree<Character>) tree).add(s.next().charAt(0))
															: ((BinarySearchTree<Character>) tree).remove(s.next().charAt(0));
						case "Double":
							return (id == 0)	? new BinarySearchTree<Double>(null)
												: (id == 1) ? ((BinarySearchTree<Double>) tree).add(s.nextDouble())
															: ((BinarySearchTree<Double>) tree).remove(s.nextDouble());
						case "Float":
							return (id == 0)	? new BinarySearchTree<Float>(null)
												: (id == 1) ? ((BinarySearchTree<Float>) tree).add(s.nextFloat())
															: ((BinarySearchTree<Float>) tree).remove(s.nextFloat());
						case "Integer":
							return (id == 0)	? new BinarySearchTree<Integer>(null)
												: (id == 1) ? ((BinarySearchTree<Integer>) tree).add(s.nextInt())
															: ((BinarySearchTree<Integer>) tree).remove(s.nextInt());
						case "Long":
							return (id == 0)	? new BinarySearchTree<Long>(null)
												: (id == 1) ? ((BinarySearchTree<Long>) tree).add(s.nextLong())
															: ((BinarySearchTree<Long>) tree).remove(s.nextLong());
						case "Short":
							return (id == 0)	? new BinarySearchTree<Short>(null)
												: (id == 1) ? ((BinarySearchTree<Short>) tree).add(s.nextShort())
															: ((BinarySearchTree<Short>) tree).remove(s.nextShort());
						case "String":
							return (id == 0)	? new BinarySearchTree<String>(null)
												: (id == 1) ? ((BinarySearchTree<String>) tree).add(s.next())
															: ((BinarySearchTree<String>) tree).remove(s.next());
					}
				}
			}

			BinarySearchTree<? extends Comparable<?>> tree;
		};

		var bst = new Program();
		var input = 0;
		var s = new Scanner(System.in);
		var types = new String[]
		{
			"Boolean",
			"Byte",
			"Character",
			"Double",
			"Float",
			"Integer",
			"Long",
			"Short",
			"String"
		};

		while (true)
		{
			System.out.println("Please input the leading identifier to pick the Node type from the following types:");
			System.out.println();

			for (; input < types.length; ++input)
			{
				System.out.println((input + 1) + ". " + types[input]);
			}

			System.out.println();

			input = s.hasNextInt() ? s.nextInt() : 0;

			if ((input < 1) || (input > 9))
			{
				System.out.println();
				continue;
			}

			bst.tree = (BinarySearchTree<? extends Comparable<?>>) bst.operate(0, s, types[input - 1]);
			bst.tree.remove(null);
			break;
		}

		bst.menu(s, types[input - 1]);
	}

	/**
	 * Removes a {@code Node} containing the {@code value} from {@code this BinarySearchTree}.
	 * <p>
	 * <i>The {@code value} is used to determine the subtree where the {@code Node} is deleted from.</i>
	 *
	 * @param value The value to be deleted, contained in an existing {@code Node}.
	 * @return The deleted {@code Node}.
	 * @throws IllegalArgumentException if the {@code value} does not exist.
	 */
	public Node<T> remove(T value) throws IllegalArgumentException
	{
		if (root.value == value)
		{
			var node = root;

			root = null;

			return node;
		}

		return root.remove(value);
	}

	/**
	 * Performs <a href="https://en.wikipedia.org/wiki/Tree_traversal">Traversal</a> of {@code this BinarySearchTree}.
	 * <p>
	 * <i><a href="https://en.wikipedia.org/wiki/Depth-first_search">Depth First Search</a> is the algorithm used.</i>
	 *
	 * @param traversal The {@link Node.Traversal} order.
	 */
	public Queue<T> traverse(Node.Traversal traversal)
	{
		var queue = new ArrayDeque<T>();
		var stack = new ArrayDeque<SimpleEntry<Node<T>, Integer>>();
		var traverseLeft = (Function<SimpleEntry<Node<T>, Integer>, Boolean>) ((top) ->
		{
			if ((top.getKey().left != null) && ((top.getValue() & 1) == 0))
			{
				stack.push(new SimpleEntry<Node<T>, Integer>(top.getKey().left, 0));
				top.setValue(top.getValue() | 1);

				return true;
			}

			return false;
		});
		var traverseRight = (Function<SimpleEntry<Node<T>, Integer>, Boolean>) ((top) ->
		{
			if ((top.getKey().right != null) && ((top.getValue() & 2) == 0))
			{
				stack.push(new SimpleEntry<Node<T>, Integer>(top.getKey().right, 0));
				top.setValue(top.getValue() | 2);

				return true;
			}

			return false;
		});

		stack.push(new SimpleEntry<Node<T>, Integer>(root, 0));

		while (!stack.isEmpty())
		{
			var top = stack.peek();

			if (EnumSet.of(Node.Traversal.INORDER, Node.Traversal.POSTORDER).contains(traversal))
			{
				if (traverseLeft.apply(top))
				{
					continue;
				}
			}

			if (EnumSet.of(Node.Traversal.INORDER, Node.Traversal.PREORDER).contains(traversal))
			{
				queue.add(stack.pop().getKey().value);

				if (traversal == Node.Traversal.PREORDER)
				{
					traverseRight.apply(top);
					traverseLeft.apply(top);

					continue;
				}
			}

			if (traverseRight.apply(top))
			{
				continue;
			}

			if (traversal == Node.Traversal.POSTORDER)
			{
				queue.add(stack.pop().getKey().value);
			}
		}

		return queue;
	}

	Node<T> root;
};