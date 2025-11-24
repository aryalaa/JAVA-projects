/**
   A class to represent the basic components of a question, including text, answer, and level of difficulty.
   The class includes accessor methods for these variables.
*/

public class Question
{
	private int    level;
	private String text;
   private String answer;
	
   /**
      Constructor to initialize the question text, answer, and difficulty level.
      @param q the question text
      @param a the question answer
      @param diff the difficulty level
   */
   public Question(String q, String a, int diff)
   {
      text     = q;
      answer   = a;
      level    = diff;
   }
   
   /**
      Returns the question text
      @return the question text
   */
	public String getText()
	{
		return text;
	}
   
    /**
      Returns the question answer
      @return the question answer
   */
	public String getAnswer()
	{
		return answer;
	}

	
   /**
      Returns the difficulty level
      @return the difficulty level
   */
	public int getDifficulty()
	{
		return level;
	}
}