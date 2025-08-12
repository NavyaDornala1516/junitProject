package IPLTesting;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class MatchesPerYear {

    public static Map<String, Integer> NoOfMatches(File matches) throws IOException {
        Map<String, Integer> matchesPerYear = new HashMap<>();

        if (!matches.exists()) {
            System.out.println("File does NOT exist: " + matches.getAbsolutePath());
            throw new IOException("File not found!");
        }

        try(BufferedReader reader = new BufferedReader((new FileReader(matches)))) {
            int lineCount = 0;
            String line;

            while ((line = reader.readLine()) != null) {
                lineCount++;

                // Skip header only on the first line
                if (lineCount == 1 && line.contains("season")) {
                    System.out.println("Skipping header line");
                    continue;
                }

                String[] fields = line.split(",", -1);
                if (fields.length > 1) {
                    String season = fields[1].trim();

                    matchesPerYear.put(season, matchesPerYear.getOrDefault(season, 0) + 1);
                } else {
                    System.out.println("Skipping line due to insufficient fields");
                }
            }
        }
        catch (IOException e){
            System.out.println(e.getMessage());
        }
        return matchesPerYear;
    }
}
