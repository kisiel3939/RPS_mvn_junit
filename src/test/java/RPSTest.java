import static org.junit.jupiter.api.Assertions.assertEquals;

import org.example.RPS;
import org.junit.jupiter.api.Test;

public class RPSTest {

   @Test
   public void testExampleGuide() {
      String[] strategyGuide = {"A Y", "B X", "C Z"};
      int expectedScore = 15;
      int actualScore = RPS.calculateTotalScore(strategyGuide);
      assertEquals(expectedScore, actualScore);
   }

   @Test
   public void testEmptyGuide() {
      String[] strategyGuide = {};
      int expectedScore = 0;
      int actualScore = RPS.calculateTotalScore(strategyGuide);
      assertEquals(expectedScore, actualScore);
   }

   @Test
   public void testDrawsOnly() {
      String[] strategyGuide = {"A X", "B Y", "C Z"};
      int expectedScore = 15; // 4+5+6 = 15
      int actualScore = RPS.calculateTotalScore(strategyGuide);
      assertEquals(expectedScore, actualScore);
   }
}