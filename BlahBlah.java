import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Locale;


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
		
		
		System.out.println("Total words: " + words.size());

	}
}