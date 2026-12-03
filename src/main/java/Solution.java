import javax.sound.sampled.SourceDataLine;

public class Solution {
    /**
     * DO NOT MODIFY THE METHOD NAME OR THE PARAMETERS
     * PLEASE REFER TO THE PROBLEMS.MD FILE FOR QUESTION DETAILS
     **/

    public Solution() {}

    public String everyOtherChar(String str) {
        for (int o = 0; o <= str.length(); o+=2)
        {
           
        }
        return "";
        
    }

    public int halvingSteps(int num) {
       int i = 0;
        while (num > 1) {
            num = (num / 2);
        
            i = i + 1;
        }
        return i;
    }

    public double factorial(int num) {
        //implement code here
        double total = num;
        if (num == 0)
            {
            total = 1.0;
            
        }
        else {
        for (int q = num - 1; q > 1; q--)
        {
total = total * q;
        }}
        return total;}
    
        //whats the 2 buttons to fix the line/codestructure
    

    public String rightTriangle(int rows, String symbol)

    {
     String watermk = ("");
      for (int r = 0; r <= rows; r++) {
       
        for (int ltr = 0; ltr < r; ltr++) {

watermk += (symbol);

        }
        watermk +=  ("\n");
      }
        return watermk;
    }

}

