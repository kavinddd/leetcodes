
class Solution {

	public static int firstOccurenceLogN(int[] xs, int target) {
		int left = 0;
		int right = xs.length - 1;

		int best = -1;

		while (left <= right) {
			int mid = left + (right - left) / 2;

			if (xs[mid] == target) {
				best = mid;
				right = mid - 1;
			} else if (xs[mid] < target)
				left = mid + 1;
			else
				right = mid - 1;

		}

		return best;
	}

	public static void main(String[] args) {
		System.out.println(firstOccurenceLogN(new int[] { 1, 2, 2, 2, 3 }, 2));

	}

}
