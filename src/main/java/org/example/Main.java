package org.example;

import static org.example.RPS.calculateTotalScore;

public class Main {
   public static void main(String[] args) {

      String[] exampleInput = {
            "A Y",
            "B X",
            "C Z"
      };

      int result = calculateTotalScore(exampleInput);
      System.out.println("Total score = " + result); // should print 15
   }
}