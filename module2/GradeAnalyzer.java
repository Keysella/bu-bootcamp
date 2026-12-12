import java.io.*;
import java.util.ArrayList;
 
public class GradeAnalyzer {

    static int invalidCount = 0;

    public static void main(String[] args) {
        // Step 1: read scores from file
        String inputFile = "scores.txt";
        if (args.length > 0) {
            inputFile = args[0];
        }
        System.out.println("Reading file: " + inputFile);
        ArrayList<Integer> scores = readScores(inputFile);
        System.out.println(scores);

        if (scores.isEmpty()) {
            System.out.println("No valid scores found in " + inputFile + ". Nothing to analyze.");
        }
        // Step 2: calculate statistics
        double average = calculateAverage(scores);
        System.out.println(average);

        // Step 5: Highest and Lowest Scores
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;
        int i;
        for (i = 0; i < scores.size(); i++) {
            if (scores.get(i) > highest) {
                highest = scores.get(i);
            }
            if (scores.get(i) < lowest) {
                lowest = scores.get(i);
            }
        }
        if (scores.isEmpty()) {
            highest = 0;
            lowest = 0;
        }
        System.out.println("Highest: " + highest);
        System.out.println("Lowest: " + lowest);

        // Step 6 Count the Grade Bands
        int countA = 0;
        int countB = 0;
        int countC = 0;
        int countD = 0;
        int countF = 0;
        for (i = 0; i < scores.size(); i++) {
            if (scores.get(i) >= 90) {
                countA += 1;
            } else if (scores.get(i) >= 80) {
                countB += 1;
            } else if (scores.get(i) >= 70) {
                countC += 1;
            } else if (scores.get(i) >= 60) {
                countD += 1;
            } else {
                countF += 1;
            }
        }
        System.out.println("countA: " + countA);
        System.out.println("countB: " + countB);
        System.out.println("countC: " + countC);
        System.out.println("countD: " + countD);
        System.out.println("countF: " + countF);

        // Step 3: write and print report
        writeReport(scores, average, highest, lowest, countA, countB, countC, countD, countF, "report.txt");
    }
 
    // Returns a list of valid scores read from the file
    public static ArrayList<Integer> readScores(String filename) {
        // your code here
        ArrayList<Integer> scores = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    System.out.println("Skipping empty line.");
                    continue;
                } else {
                    try {
                        int score = Integer.parseInt(line.trim());
                        scores.add(score);
                    } catch (NumberFormatException e) {
                        System.out.println("Warning: skipping invalid value: " + line);
                        invalidCount++;
                    }
                }
            }
        }   catch (IOException e) {
            System.out.println("Could not read the file: " + e.getMessage());
        }
        return scores;
    }
 
    // Returns the average of a list of scores, or 0.0 if the list is empty
    public static double calculateAverage(ArrayList<Integer> scores) {
        // your code here
        if (scores.isEmpty()) {
            return 0.0;
        } else {
            int i;
            double total = 0.0;
            for (i = 0; i < scores.size(); i++) {
                total += scores.get(i);
            }
            double average = total / scores.size();
            return average;
        }
    } 
 
    // Writes and prints the report
    public static void writeReport(ArrayList<Integer> scores,
                                   double avg, int high, int low,
                                   int countA, int countB, int countC, int countD, int countF,
                                   String outputFile) {
        ArrayList<String> lines = new ArrayList<>();
        lines.add("=== Grade Analysis Report ===");
        lines.add(String.format("Valid scores processed: %4d", scores.size()));
        lines.add(String.format("Invalid lines skipped:  %4d", invalidCount));
        lines.add("");
        if (scores.isEmpty()) {
            lines.add("No valid scores to analyze.");
        } else {
            lines.add(String.format("Average score: %7.2f", avg));
            lines.add(String.format("Highest score: %4d", high));
            lines.add(String.format("Lowest score:  %4d", low));
            lines.add("");
            lines.add("Grade distribution:");
            lines.add(String.format("  A (90-100):   %3d", countA));
            lines.add(String.format("  B (80-89):    %3d", countB));
            lines.add(String.format("  C (70-79):    %3d", countC));
            lines.add(String.format("  D (60-69):    %3d", countD));
            lines.add(String.format("  F (below 60): %3d", countF));
        }

        System.out.println();
        int i;
        for (i = 0; i < lines.size(); i++) {
            System.out.println(lines.get(i));
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            for (i = 0; i < lines.size(); i++) {
                writer.write(lines.get(i));
                writer.newLine();
            }
            System.out.println();
            System.out.println("Report saved to " + outputFile);
        } catch (IOException e) {
            System.out.println("Could not write file: " + e.getMessage());
        }
    }
} 
