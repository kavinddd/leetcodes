import java.util.Arrays;

class Solution {

	private static int minLength(int[] xs, int target) {

		int left = 0;
		int right = 0;
		boolean isShrinking = false;

		int sum = 0;
		int shortest = Integer.MAX_VALUE;

		while (right < xs.length) {

			if (!isShrinking) {
				sum += xs[right];
			}

			if (sum >= target) {
				shortest = Math.min(shortest, right - left + 1);
				isShrinking = true;
				sum -= xs[left];
				left++;
			} else {
				isShrinking = false;
				right++;
			}
		}

		if (shortest == Integer.MAX_VALUE)
			return 0;
		return shortest;
	}

	public static void main(String[] args) {

		int[] a1 = { 2, 3, 4 };
		System.out.println(minLength(a1, 7));

	}

}
