import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Locale;
import java.util.TreeMap;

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
				String word = scanner.next().replaceAll(".,!?" , "").toLowerCase(Locale.ROOT);

				if (!word.isEmpty()) {
					words.add(word);
				}
			}
		}
		
		TreeMap<String, Integer> wordCount = new TreeMap<>();

		for (String word : words) {
			wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
		}


		
		System.out.println("Total words: " + words.size());
		System.out.println("Unique words: " + wordCount.size());
	}
}