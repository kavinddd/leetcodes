import java.util.Arrays;

class Solution {

	private static int[] findPair(int[] xs, int target) {

		int left = 0;
		int right = xs.length - 1;

		while (left < right) {
			int sum = xs[left] + xs[right];
			if (sum == target)
				return new int[] { left, right };
			if (sum > target)
				right--;
			else
				left++;

		}
		return new int[] {};
	}

	public static void main(String[] args) {

		System.out.println(Arrays.toString(findPair(new int[] { -3, 1, 4, 8, 12 }, 9)));

	}

}
