
import java.util.ArrayList;

public class GradeBook
{
   private double[] scores;

   private int scoresSize;

   /**
    * Constructor: creates a gradebook with a given capacity
    */
   public GradeBook(int capacity)
   {
      scores = new double[capacity]; 
      
      scoresSize = 0; 
   }

   /**
    * Adds a score to the gradebook
    * 
    * returns true if added, false if full
    */
   public boolean addScore(double score)
   {
      if (scoresSize < scores.length) 
      {
         scores[scoresSize] = score; 
         scoresSize++; 
         return true;
      }
      else
         return false;      
   }

   /**
    * Calculates total sum of scores
    */
   public double sum()
   {
      double total = 0;

      for (int i = 0; i < scoresSize; i++)
      {
         total = total + scores[i];
      }

      return total;
   }
      
   /**
    * Finds the minimum score
    */
   public double minimum()
   {
      if (scoresSize == 0) 
         return 0;

      double smallest = scores[0];
      
      for (int i = 1; i < scoresSize; i++)
      {
         if (scores[i] < smallest)
         {
            smallest = scores[i];
         }
      }

      return smallest;
   }

   /**
    * Calculates final score
    * drops the lowest score if more than one score exists
    */
   public double finalScore() 
   {
      if (scoresSize == 0)
         return 0;
      
      else if (scoresSize == 1)
         return scores[0];
      else
    	  
         return sum() - minimum();
   }

  public int getScoreSize()
   {
      return scoresSize;
   }

   /**
    * Returns all scores as a string separated by space
    */
   public String toString()
   {
      String result = "";
      
      for (int i = 0; i < scoresSize; i++)
    	  
      {
         result += scores[i] + " ";
      }

      return result;
   }
}