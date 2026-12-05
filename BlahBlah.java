import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Locale;
import java.util.TreeMap;
import java.util.Map;
import java.util.HashMap;

/*
Mitchell Kezer
CS 352 Data Structures
December 6, 2026
*/


public class BlahBlah {

	public static void main(String[] args) throws FileNotFoundException {
		List<String> words = new ArrayList<>();

		try (Scanner scanner = new Scanner(new File("TheGreatGatsby.txt"))) {
			while (scanner.hasNext()) {
				String word = scanner.next().replaceAll("[.,!?]" , "").toLowerCase(Locale.ROOT);

				if (!word.isEmpty()) {
					words.add(word);
				}
			}
		}

		/*
		TreeMap
		*/
		System.out.println("TreeMap Top Five Words:");
		long treeStartTime = System.nanoTime();

		TreeMap<String, Integer> treeWordCount = new TreeMap<>();

		for (String word : words) {
			treeWordCount.put(word, treeWordCount.getOrDefault(word, 0) + 1);
		}

		printTopFive(treeWordCount);

		long treeEndTime = System.nanoTime();
		double treeElapsedTimeMilliseconds = (treeEndTime - treeStartTime) / 1_000_000.0;
		System.out.printf("\nTreeMap Elapsed time: %.3f ms%n" , treeElapsedTimeMilliseconds);

		/*
		HashMap
		*/

		System.out.println("\nHashMap Top Five Words:");
		long hashStartTime = System.nanoTime();

		HashMap<String, Integer> hashWordCount = new HashMap<>();

		for (String word : words) {
			hashWordCount.put(word, hashWordCount.getOrDefault(word, 0) + 1);
		}

		printTopFive(hashWordCount);

		long hashEndTime = System.nanoTime();
		double hashElapsedTimeMilliseconds = (hashEndTime - hashStartTime) / 1_000_000.0;
		System.out.printf("\nHashMap Elapsed time: %.3f ms%n" , hashElapsedTimeMilliseconds);

		/*
		System.out.println("\nTotal words: " + words.size());
		System.out.println("TreeMap unique words: " + treeWordCount.size());
		System.out.println("HashMap unique words: " + hashWordCount.size());
		*/

	}

	private static void printTopFive(Map<String, Integer> wordCount) {
		List<Map.Entry<String, Integer>> topFiveWords = new ArrayList<>();

		for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
			if (entry.getKey().length() <= 6) {
				continue;
			}

			int position = 0;
			while (position < topFiveWords.size() && topFiveWords.get(position).getValue() 
				>= entry.getValue()) {
				position++;
			}

			if (position < 5) {
				topFiveWords.add(position, entry);
				if (topFiveWords.size() > 5) {
					topFiveWords.remove(5);
				}
			}
		}

		// System.out.println("\nTop 5 most common words longer than 6 characters:");
		for (Map.Entry<String, Integer> entry : topFiveWords) {
			System.out.println(entry.getKey() + ": " + entry.getValue());
		}
	}
}