import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

class Solution {

	private static boolean isAnagram(String s1, String s2) {
		Function<String, Map<Character, Integer>> countFrequency = s -> {
			var count = new HashMap<Character, Integer>();
			for (int i = 0; i < s.length(); i++) {
				char c = s.charAt(i);
				count.put(c, count.getOrDefault(c, 0) + 1);
			}
			return count;
		};
		var t1 = countFrequency.apply(s1);
		var t2 = countFrequency.apply(s2);
		return t1.equals(t2);
	}

	public static void main(String[] args) {
		System.out.println(isAnagram("aab", "abb"));
	}

}
