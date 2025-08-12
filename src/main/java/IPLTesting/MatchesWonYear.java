package IPLTesting;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;


public class MatchesWonYear {
    public static Map<String, Map<String, Integer>> NoOfWons(File matches) throws IOException {

        Map<String, Map<String, Integer>> NoOfMatchesWon = new HashMap<>();

        if (!matches.exists()) {
            throw new IOException("File not Found");
        }

        try( BufferedReader reader = new BufferedReader(new FileReader(matches))) {
            int counter = 0;

            String line;
            while ((line = reader.readLine()) != null) {
                counter++;

                // Skip header only on the first line
                if (counter == 1 && line.contains("season")) {
                    continue;
                }

                String[] fields = line.split(",", -1);
                if (fields.length <= 10) {
                    continue;
                }

                String season = fields[1].trim();
                String winner = fields[10].trim();

                if (winner.isEmpty()) {
                    continue;
                }
                Map<String, Integer> MatchesWon = NoOfMatchesWon.getOrDefault(season, new HashMap<>());
                MatchesWon.put(winner, MatchesWon.getOrDefault(winner, 0) + 1);
                NoOfMatchesWon.put(season, MatchesWon);
            }
        }
        catch(IOException e) {
            System.out.println(e.getMessage());
        }
        return NoOfMatchesWon;
    }
}
