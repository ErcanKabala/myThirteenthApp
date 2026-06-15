import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String inputPath;
        File inputFile;

        while (true) {
            System.out.print("Enter input file path: ");
            inputPath = scanner.nextLine();
            inputFile = new File(inputPath);
            if (inputFile.exists()) {
                break;
            } else {
                System.out.println("File not found! Please try again.");
            }
        }

        System.out.print("Enter output file path: ");
        String outputPath = scanner.nextLine();

        Map<String, Integer> wordCount = new TreeMap<>();
        int totalWords = 0;

        try (Scanner fileScanner = new Scanner(inputFile)) {
            while (fileScanner.hasNext()) {
                String word = fileScanner.next().toLowerCase().replaceAll("[^a-zA-Z0-9]", "");
                if (!word.isEmpty()) {
                    totalWords++;
                    wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error reading file.");
            return;
        }

        System.out.println("Total words: " + totalWords);
        System.out.println("Word occurrences:");
        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(outputPath))) {
            writer.println("Input file: " + inputPath);
            writer.println("Total words: " + totalWords);
            writer.println("Word occurrences:");
            for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
                writer.println(entry.getKey() + ": " + entry.getValue());
            }
            System.out.println("Results saved to: " + outputPath);
        } catch (IOException e) {
            System.out.println("Error writing output file.");
        }
    }
}