/**
 * Date: 02/07/2024
 * Course: CSCI 2073
 * Description: This  program represents a Trivia Game.It  consists of some method which gives the most difficulty levl,rating 
 * and check the answer  and provide correct answer to provided question.
 * On my honor, I have neither given nor received unauthorized help while completing this assignment.
 * Author: Aadarsha Aryal
 * CWID: 30158566
 */
import java.io.File; // Importing the file
import java.io.FileNotFoundException; // Importing class to handle errors
import java.util.ArrayList; // Importing ArrayList
import java.util.Scanner; // Importing Scanner class

public class TriviaGame
 {
    
    private ArrayList<Question> questionArray; //  Creating a ArrayList to store questions 
    /**
     * Constructor for TriviaGame.
     *Reads questions from the given file.
     * 
     * @param filename the name of the file containing trivia questions.
     */
    public TriviaGame(String filename)
     {
        questionArray = new ArrayList<>();
        try
         {
            Scanner scanner = new Scanner(new File(filename));
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split("~", 3);
                String questionText = parts[0].trim();
                String answer = parts[1].trim();
                int difficulty = Integer.parseInt(parts[2].trim());
                questionArray.add(new Question(questionText, answer, difficulty));
            }
            scanner.close();
        }
         catch (FileNotFoundException e)
          {
            System.out.println("Error: File not found");
        }
    }

    /**
     * Get the difficulty level of the most difficult question.
     * 
     * @return the difficulty level
     */
    public int getMostDifficult()
     {
        int maxDifficulty = questionArray.get(0).getDifficulty();
        for (int i = 0; i < questionArray.size(); i++)
         {
            Question obj = questionArray.get(i);
            maxDifficulty = Math.max(maxDifficulty, obj.getDifficulty());
        }
        return maxDifficulty;
    }

    /**
     * Get the rating of the trivia game
     * It is calculated based on the average difficulty level of the questions.
     * 
     * @return the rating of the trivia game: "Expert", "Intermediate", or "Beginner".
     */
    public String getRating()
     {
        if (questionArray.isEmpty())
         {
            return "No questions available";
        }
        int totalDifficulty  = 0;
        int max = questionArray.get(0).getDifficulty();
        int min = questionArray.get(0).getDifficulty();
        for (int i = 0; i < questionArray.size(); i++) 
        {
            Question obj = questionArray.get(i);
            max = Math.max(max, obj.getDifficulty());
            min = Math.min(min, obj.getDifficulty());
            totalDifficulty += obj.getDifficulty();
        }
        double averageDifficulty;
        if(max != min)
         {
            averageDifficulty = (totalDifficulty - max - min ) / (questionArray.size() - 2);
        } 
        else
         {
            averageDifficulty = (totalDifficulty - max) / (questionArray.size() - 1);
        }
        if (averageDifficulty >= 70.0)
         {
            return "Expert";
        }
         else if (averageDifficulty >= 50.0)
         {
            return "Intermediate";
        } else
         {
            return "Beginner";
        }
    }

    /**
     * Get a question with a difficulty level between the two  given minimum and maximum difficulty levels.
     * 
     * @param min The minimum difficulty level.
     * @param max The maximum difficulty level.
     * @return Question within the specified difficulty range.
     */
    public String getQuestion(int min, int max)
    
     {
        for (int i = 0; i < questionArray.size(); i++)
         {
            Question obj = questionArray.get(i);
            int difficulty = obj.getDifficulty();
            if (difficulty > min && difficulty <= max)
             {
                return obj.getText();
            }
        }
        return "NONE";
    }

    /**
     * Check if the provided answer is correct or not  for the given question.
     * 
     * @param question checking the question
     * @param answer  answer provided by the user.
     * @return true if the answer is correct, false otherwise.
     */
    public boolean checkAnswer(String question, String answer)
     {
        for (int i = 0; i < questionArray.size(); i++)
         {
            Question obj = questionArray.get(i);
            if (obj.getText().equalsIgnoreCase(question)) 
            {
                return obj.getAnswer().equalsIgnoreCase(answer);
            }
        }
        return false;
    }
}