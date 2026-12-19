package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> auMap = new HashMap<>();

		// Phase 1: for each char, count in how many dictionaries it maps to each string
		for (Map<Character, Set<String>> map : mapsList) {
			for (char ch : map.keySet()) {
				auMap.putIfAbsent(ch, new HashMap<>());
				Map<String, Integer> strCounts = auMap.get(ch);
				for (String str : map.get(ch)) {
					strCounts.put(str, strCounts.getOrDefault(str, 0) + 1);
				}
			}
		}

		// Phase 2: for each char, take the maximum count (0 if mapped only to empty sets)
		Map<Character, Integer> result = new HashMap<>();
		for (char ch : auMap.keySet()) {
			int maxCount = 0;
			for (int count : auMap.get(ch).values()) {
				if (count > maxCount) {
					maxCount = count;
				}
			}
			result.put(ch, maxCount);
		}

		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> newList = new ArrayList<>(lst);
		Collections.sort(newList,(a,b) -> Double.compare(Math.cos(a%p), Math.cos(b%p)));
		return newList;
	}
	
}
