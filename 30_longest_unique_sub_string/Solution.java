import java.util.HashMap;

class Solution {

	public static int longestUniqueSubString(String s) {

		var seen = new HashMap<Character, Integer>();

		var left = 0;
		var right = 0;
		var max = 0;

		while (right < s.length()) {
			var c = s.charAt(right);

			if (seen.containsKey(c)) {
				left = Math.max(left, seen.get(c) + 1);

			}

			var diff = right - left + 1;
			if (diff > max)
				max = diff;

			seen.put(c, right);
			right++;
		}

		return max;
	}

	public static void main(String[] args) {

		String t1 = "dvfd";
		String t2 = "abc";
		String t3 = "abba";

		System.out.println(longestUniqueSubString(t2));
		System.out.println(longestUniqueSubString(t3));

	}

}
