package org.example;

import java.util.HashMap;
import java.util.Map;

public class RPS {
   private static final Map<Character, Integer> shapeScore = new HashMap<>();
   private static final Map<String, Integer> outcomeScore = new HashMap<>();

   static {
      shapeScore.put('X', 1);
      shapeScore.put('Y', 2);
      shapeScore.put('Z', 3);

      outcomeScore.put("AX", 3);
      outcomeScore.put("AY", 6);
      outcomeScore.put("AZ", 0);

      outcomeScore.put("BX", 0);
      outcomeScore.put("BY", 3);
      outcomeScore.put("BZ", 6);

      outcomeScore.put("CX", 6);
      outcomeScore.put("CY", 0);
      outcomeScore.put("CZ", 3);
   }

   public static int calculateTotalScore(String[] strategyGuide) {
      int totalScore = 0;
      for (String round : strategyGuide) {
         if (round == null || round.trim().isEmpty()) continue;
         String[] parts = round.split("\\s+");

         if (parts.length != 2) continue;

         char opp = parts[0].charAt(0);
         char user = parts[1].charAt(0);

         Integer shpScore = shapeScore.get(user);
         Integer outScore = outcomeScore.get("" + opp + user);

         if (shpScore == null || outScore == null){
            throw new IllegalArgumentException("Invalid input on line: " + round);
         }

         totalScore += shpScore + outScore;
      }
      return totalScore;
   }
}
