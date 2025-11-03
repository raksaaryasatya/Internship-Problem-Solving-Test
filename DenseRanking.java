import java.util.ArrayList;
import java.util.List;

public class DenseRanking {
	public static int[] computeRanks(int[] leaderboard, int[] gitsScores) {
		int[] unique = deduplicateDescending(leaderboard);
		int[] result = new int[gitsScores.length];
		fillRanksRec(unique, gitsScores, 0, result);
		return result;
	}

	private static void fillRanksRec(int[] unique, int[] gitsScores, int idx, int[] out) {
		if (idx >= gitsScores.length) return;
		out[idx] = rankForScore(unique, gitsScores[idx]);
		fillRanksRec(unique, gitsScores, idx + 1, out);
	}

	private static int[] deduplicateDescending(int[] scores) {
		List<Integer> list = new ArrayList<>();
		collectUniquesRec(scores, 0, list);
		int[] out = new int[list.size()];
		copyListRec(list, 0, out);
		return out;
	}

	private static void collectUniquesRec(int[] scores, int idx, List<Integer> list) {
		if (idx >= scores.length) return;
		if (list.isEmpty() || list.get(list.size() - 1) != scores[idx]) {
			list.add(scores[idx]);
		}
		collectUniquesRec(scores, idx + 1, list);
	}

	private static void copyListRec(List<Integer> list, int idx, int[] out) {
		if (idx >= list.size()) return;
		out[idx] = list.get(idx);
		copyListRec(list, idx + 1, out);
	}

	private static int rankForScore(int[] uniquesDesc, int score) {
		int pos = lowerBoundDescRec(uniquesDesc, score, 0, uniquesDesc.length);
		return pos + 1; 
	}

	private static int lowerBoundDescRec(int[] arr, int score, int lo, int hi) {
		if (lo >= hi) return lo;
		int mid = lo + ((hi - lo) >>> 1);
		if (arr[mid] <= score) {
			return lowerBoundDescRec(arr, score, lo, mid);
		} else {
			return lowerBoundDescRec(arr, score, mid + 1, hi);
		}
	}

	private static int[] readIntArray(java.util.Scanner sc) {
		String line = sc.nextLine().trim();
		int count = countTokens(line);
		return parseIntArrayFromString(line, count);
	}

	private static int countTokens(String s) {
		return countTokensRec(s, 0, 0, false);
	}

	private static int countTokensRec(String s, int idx, int count, boolean inToken) {
		if (idx >= s.length()) return inToken ? count + 1 : count;
		char c = s.charAt(idx);
		boolean isSpace = Character.isWhitespace(c);
		if (isSpace) {
			return countTokensRec(s, idx + 1, inToken ? count + 1 : count, false);
		} else {
			return countTokensRec(s, idx + 1, count, true);
		}
	}

	private static int[] parseIntArrayFromString(String s, int size) {
		int[] out = new int[size];
		return parseFill(out, 0, s, 0);
	}

	private static int[] parseFill(int[] out, int writeIdx, String s, int readIdx) {
		if (writeIdx >= out.length) return out;
		int[] tokenRes = readNextTokenAsInt(s, readIdx);
		out[writeIdx] = tokenRes[0];
		return parseFill(out, writeIdx + 1, s, tokenRes[1]);
	}

	private static int[] readNextTokenAsInt(String s, int idx) {
		int start = skipSpaces(s, idx);
		int end = scanNonSpaces(s, start);
		int val = parseIntRec(s, start, end, 0, 1);
		return new int[] { val, end };
	}

	private static int skipSpaces(String s, int idx) {
		if (idx >= s.length()) return idx;
		if (Character.isWhitespace(s.charAt(idx))) return skipSpaces(s, idx + 1);
		return idx;
	}

	private static int scanNonSpaces(String s, int idx) {
		if (idx >= s.length()) return idx;
		if (Character.isWhitespace(s.charAt(idx))) return idx;
		return scanNonSpaces(s, idx + 1);
	}

	private static int parseIntRec(String s, int start, int end, int acc, int sign) {
		if (start >= end) return acc * sign;
		char c = s.charAt(start);
		if (c == '+') return parseIntRec(s, start + 1, end, acc, 1);
		if (c == '-') return parseIntRec(s, start + 1, end, acc, -1);
		int digit = c - '0';
		return parseIntRec(s, start + 1, end, acc * 10 + digit, sign);
	}

	private static void printArrayRec(int[] arr, int idx) {
		if (idx >= arr.length) return;
		if (idx > 0) System.out.print(" ");
		System.out.print(arr[idx]);
		printArrayRec(arr, idx + 1);
	}

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		System.out.print("Input : ");
		int n = sc.nextInt();
		sc.nextLine();
		int[] leaderboard = readIntArray(sc);
		int m = sc.nextInt();
		sc.nextLine();
		int[] gits = readIntArray(sc);
		int[] ranks = computeRanks(leaderboard, gits);
		System.out.println("\nOutput :");
		printArrayRec(ranks, 0);
		System.out.println();
	}
}

