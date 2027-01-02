import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Map.Entry;

class Solution {
	public static String[] mostIndebted(String[] borrowers, String[] lenders, int[] amounts) {

		Map<String, Integer> state = new TreeMap<>();

		for (int i = 0; i < borrowers.length; i++) {
			var borrower = borrowers[i];
			var lender = lenders[i];
			var amount = amounts[i];

			state.put(lender, state.getOrDefault(lender, 0) + amount);
			state.put(borrower, state.getOrDefault(borrower, 0) - amount);
		}

		System.out.println(state);

		int min = 0;
		List<String> result = new ArrayList<String>();

		for (String name : state.keySet()) {
			var amount = state.get(name);

			if (amount < min) {
				min = amount;
				result.clear();
			}

			if (amount <= min) {
				result.add(name);
			}

		}

		return result.toArray(String[]::new);
	}

	public static void main(String[] args) {
		String[] borrowers = { "a" };
		String[] lenders = { "b" };
		int[] amounts = { 10 };

		System.out.println(
				Arrays.toString(mostIndebted(borrowers, lenders, amounts)));

	}

}
