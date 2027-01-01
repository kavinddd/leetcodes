import java.util.HashMap;

class Solution {

	private static Character firstUniqueCharacterInAString(String s) {
		var frequency = new HashMap<Character, Integer>();

		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			frequency.put(c, frequency.getOrDefault(c, 0) + 1);
		}

		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if (frequency.get(c) == 1) {
				return c;
			}
		}

		return null;
	}

	public static void main(String[] args) {

	}

}
