import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Locale;
import java.util.TreeMap;
import java.util.Map;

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

		long startTime = System.nanoTime();

		TreeMap<String, Integer> wordCount = new TreeMap<>();

		for (String word : words) {
			wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
		}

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

		System.out.println("Total words: " + words.size());
		System.out.println("Unique words: " + wordCount.size());

		System.out.println("\nTop 5 most common words longer than 6 characters:");
		for (Map.Entry<String, Integer> entry : topFiveWords) {
			System.out.println(entry.getKey() + ": " + entry.getValue());
		}

		long endTime = System.nanoTime();
		double elapsedTimeMilliseconds = (endTime - startTime) / 1_000_000.0;
		System.out.printf("\nTreeMap Elapsed time: %.3f ms%n" , elapsedTimeMilliseconds);
	}
}