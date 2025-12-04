import java.util.Scanner;

public class Main {
public static void main(String[] args) {
      Scanner scnr = new Scanner(System.in);
      
      boolean[] chptList = new boolean[16]; // Valid chapters are 1-15. 1 means include, 0 exclude. Element 0 unused. 
      int includeChpt;
      int i, j;
      
      // Get the chapter selections
      for (i = 1; i <= 15; ++i) {
         includeChpt = scnr.nextInt(); 
         if (includeChpt==1) {
            chptList[i] = true;
         }
         else {  
            
            chptList[i] = false;
         }
      }
      boolean anyPrinted = false;

      i = 1;
      while (i <= 15) {
         if (chptList[i]) {
            anyPrinted = true;

            int start = i;
            int end = i;

            // Detect run of consecutive true values
            j = i + 1;
            while (j <= 15 && chptList[j]) {
               end = j;
               j++;
            }

            int length = end - start + 1;

            if (length >= 3) {
              
               System.out.print(start + "-" + end + " ");
               i = end + 1;
            }
            else {
              
               for (int k = start; k <= end; k++) {
                  System.out.print(k + " ");
               }
               i = end + 1;
            }
         }
         else {
            i++;
         }
      }

      if (!anyPrinted) {
         System.out.print("None ");
      }

      System.out.println();
      /* Type your code here. */
   }

}
