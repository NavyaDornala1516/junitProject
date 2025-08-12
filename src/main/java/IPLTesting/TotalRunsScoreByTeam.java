package IPLTesting;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class TotalRunsScoreByTeam {
    public static Map<String, Integer> score(File deliveries) throws FileNotFoundException{

        Map<String, Integer> scoreByTeam = new HashMap<>();

        if(!deliveries.exists()){
            throw new FileNotFoundException("File not Found");
        }

        Scanner sc = new Scanner(deliveries);
        int counter = 0;
        while(sc.hasNextLine()){
            String line = sc.nextLine();
            counter++;

            // Skip header only on the first line
            if(counter == 1 && line.contains("match_id")){
                continue;
            }

            String[] fields = line.split(",");
            String batting_team = fields[2];
            Integer runs = Integer.valueOf(fields[17]);

            scoreByTeam.put(batting_team, scoreByTeam.getOrDefault(batting_team, 0) + runs);
        }
        return scoreByTeam;
    }
}
