public class SloanesOEIS {
	public static int[] generateSequence(int n) {
		if (n <= 0)
			return new int[0];
		int[] result = new int[n];
		fillRecursively(result, 0);
		return result;
	}

	private static void fillRecursively(int[] result, int index) {
		if (index >= result.length)
			return;
		result[index] = index * (index + 1) / 2 + 1;
		fillRecursively(result, index + 1);
	}

	public static String joinWithDashes(int[] arr) {
		return joinWithDashesRec(arr, 0, new StringBuilder()).toString();
	}

	private static StringBuilder joinWithDashesRec(int[] arr, int index, StringBuilder sb) {
		if (index >= arr.length)
			return sb;
		if (index > 0)
			sb.append('-');
		sb.append(arr[index]);
		return joinWithDashesRec(arr, index + 1, sb);
	}

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		System.out.print("Input: ");
		int n = sc.nextInt();
		int[] seq = generateSequence(n);
		System.out.println("Output : " + joinWithDashes(seq));
	}
}
