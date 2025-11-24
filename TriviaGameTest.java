public class TriviaGameTest
{
  public static void main(String [] args)
   {
      TriviaGame game = new TriviaGame("beatlestrivia.txt");
      System.out.println("The most difficult question has level = " + game.getMostDifficult() + "\n");  // 75
      System.out.println("Sample question for beginners: " + game.getQuestion(32, 45) + "?");
      boolean ok = game.checkAnswer("Who was the original drummer of The Beatles", "Pete Best");
      if (ok)
         System.out.println("Pete Best is the correct answer!!\n");                          // CORRECT
      else
         System.out.println("Pete Best is an incorrect answer!!\n");
      System.out.println("The overall game rating is " + game.getRating().toUpperCase());    // INTERMEDIATE 
   }
}
