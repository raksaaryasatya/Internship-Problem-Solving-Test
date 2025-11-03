public class HighestPalindrome {
	public static String highestValuePalindrome(String s, int k) {
		if (s == null || s.isEmpty())
			return "-1";
		char[] chars = s.toCharArray();
		if (!allDigitsRec(chars, 0))
			return "-1"; 
		boolean[] changed = new boolean[chars.length];
		int needed = makePalindromeMinChanges(chars, 0, chars.length - 1, 0, changed);
		if (needed > k)
			return "-1";
		int remaining = k - needed;
		maximizeWithNines(chars, 0, chars.length - 1, remaining, changed);
		return new String(chars);
	}

	private static boolean allDigitsRec(char[] a, int i) {
		if (i >= a.length)
			return true;
		char c = a[i];
		boolean isDigit = (c >= '0' && c <= '9');
		return isDigit && allDigitsRec(a, i + 1);
	}

	private static int makePalindromeMinChanges(char[] a, int i, int j, int used, boolean[] changed) {
		if (i >= j)
			return used;
		char left = a[i];
		char right = a[j];
		if (left == right) {
			return makePalindromeMinChanges(a, i + 1, j - 1, used, changed);
		}
		if (left > right) {
			a[j] = left;
			changed[i] = true; 
			return makePalindromeMinChanges(a, i + 1, j - 1, used + 1, changed);
		} else {
			a[i] = right;
			changed[i] = true;
			return makePalindromeMinChanges(a, i + 1, j - 1, used + 1, changed);
		}
	}

	private static int maximizeWithNines(char[] a, int i, int j, int remaining, boolean[] changed) {
		if (i > j)
			return remaining;
		if (i == j) {
			if (remaining > 0 && a[i] != '9') {
				a[i] = '9';
				return remaining - 1;
			}
			return remaining;
		}
		boolean alreadyNinePair = (a[i] == '9' && a[j] == '9');
		if (!alreadyNinePair) {
			if (changed[i]) {
				if (remaining >= 1) {
					a[i] = '9';
					a[j] = '9';
					remaining -= 1;
				}
			} else {
				if (remaining >= 2) {
					a[i] = '9';
					a[j] = '9';
					remaining -= 2;
				}
			}
		}
		return maximizeWithNines(a, i + 1, j - 1, remaining, changed);
	}

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		System.out.print("Input:\nstring: ");
		String s = sc.nextLine().trim();
		System.out.print("k: ");
		int k = sc.nextInt();
		String res = highestValuePalindrome(s, k);
		System.out.println("Output: " + res);
	}
}

