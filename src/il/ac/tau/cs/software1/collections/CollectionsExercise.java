package il.ac.tau.cs.software1.collections;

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
		// TODO: implement
		Map<Character, Map<String, Integer>> counterDict = new HashMap<>();
		for (Map<Character, Set<String>> dictMap: mapsList){
			for(Character charKey: dictMap.keySet()){
				if (!counterDict.containsKey(charKey)){
					counterDict.put(charKey, new HashMap<>());
				}
				Set<String> strs = dictMap.get(charKey);
				for (String s: strs) {
					Map<String, Integer> counts = counterDict.get(charKey);
					counts.put(s, counts.getOrDefault(s, 0) + 1);
				}
			}
		}
		Map<Character, Integer> result = new HashMap<>();
		for (Character charKey: counterDict.keySet()){
			int best = 0;
			for (int count: counterDict.get(charKey).values()){
				if (count > best){
					best = count;
				}
			}
			result.put(charKey, best);
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		// TODO: implement
		return null;
	}
}
