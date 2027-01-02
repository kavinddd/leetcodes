import java.util.HashMap;
import java.util.Map;

class Solution {

	public static long countSubarray(int[] nums, int target) {
		Map<Integer, Integer> prefix = new HashMap<>();
		prefix.put(0, 1);

		int sum = 0;
		long count = 0;
		for (int i = 0; i < nums.length; i++) {
			sum += nums[i];
			int require = sum - target;
			count += prefix.getOrDefault(require, 0);
			prefix.put(sum, prefix.getOrDefault(sum, 0) + 1);
		}

		return count;
	}

	public static void main(String[] args) {

		System.out.println(countSubarray(new int[] { -3, 5 }, -5));
		System.out.println(countSubarray(new int[] { 3, -1, 2, -2, 4 }, 4));
		System.out.println(countSubarray(new int[] { 5 }, 5));
		System.out.println(countSubarray(new int[] { 5 }, 0));

	}

}
