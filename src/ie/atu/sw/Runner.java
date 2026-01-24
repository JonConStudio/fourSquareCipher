/*
 * FOUR SQUARE CIPHER MENU CLASS
 * Jonathan Constantine G00485487
 */
 
package ie.atu.sw;

import java.io.File;

public class Runner {

	private static final String KEY_FILE = "./key.txt";		//sets the locatjon of the key file withiout having to put in ./key.txt everyti
	
	public static void main (String[] args) {
		/*
		 * Testing encryption function whilst building the application
		 * Comment it out once it's not needed		 * 
		 */
		
		  String key = "THEQUICKBROWNFOXJUMPOVERTHELAZYDOGS";
		  String plainText = "ATTACK THE CASTLE WALL AT DAWN";
		  
		  //replace Vigenere with FourSquare issue with key being in FourSquare() brackets (key)
		  FourSquare cipher = new FourSquare(); 
		  

			File file = new File(KEY_FILE);					//DECLARE A NEW FILE AND HIGHLIGHT IT'S LOCATION LINKING BACK TO THE TOP
			if(file.exists()) {								//If the key file exists in the correct folder then load it.
				cipher.loadKey(KEY_FILE);
			} else {										// otherwise send and error message to the user and create one using the default key. 
				System.out.println("No key file has been found. Creating " + KEY_FILE);
				cipher.saveKey(KEY_FILE);					//Save the key to the file pathname 
			}
		  
		  String cipherText = cipher.encrypt(plainText);
		  System.out.println(cipherText) ;					//comment this out if we don't need it before commiting
		//  System.out.println(cipher.decrypt(cipherText));	//comment this out if we don't need it before submitting the assignment
		
		  
		//Step one load the menu on the screen using the menu class 
		Menu m = new Menu();
		m.start();
		
	}
}




	/*
	 *  Terminal Progress Meter
	 *  -----------------------
	 *  You might find the progress meter below useful. The progress effect 
	 *  works best if you call this method from inside a loop and do not call
	 *  System.out.println(....) until the progress meter is finished.
	 *  
	 *  Please note the following carefully:
	 *  
	 *  1) The progress meter will NOT work in the Eclipse console, but will
	 *     work on Windows (DOS), Mac and Linux terminals.
	 *     
	 *  2) The meter works by using the line feed character "\r" to return to
	 *     the start of the current line and writes out the updated progress
	 *     over the existing information. If you output any text between 
	 *     calling this method, i.e. System.out.println(....), then the next
	 *     call to the progress meter will output the status to the next line.
	 *      
	 *  3) If the variable size is greater than the terminal width, a new line
	 *     escape character "\n" will be automatically added and the meter won't
	 *     work properly.  
	 *  
	 * 
	 */
	
	/*
	public static void printProgress(int index, int total) {
		if (index > total) return;	//Out of range
        int size = 50; 				//Must be less than console width
	    char done = '█';			//Change to whatever you like.
	    char todo = '░';			//Change to whatever you like.
	    
	    //Compute basic metrics for the meter
        int complete = (100 * index) / total;
        int completeLen = size * complete / 100;
 	*/
        
        
        
        /*
         * A StringBuilder should be used for string concatenation inside a 
         * loop. However, as the number of loop iterations is small, using
         * the "+" operator may be more efficient as the instructions can
         * be optimized by the compiler. Either way, the performance overhead
         * will be marginal.  
         */
	
	
	/*
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < size; i++) {
        	sb.append((i < completeLen) ? done : todo);
        }
        

      */  
        
        
        /*
         * The line feed escape character "\r" returns the cursor to the 
         * start of the current line. Calling print(...) overwrites the
         * existing line and creates the illusion of an animation.
         */
	
	
	/*
        System.out.print("\r" + sb + "] " + complete + "%");
        
        //Once the meter reaches its max, move to a new line.
        if (done == total) System.out.println("\n");
    }	
    
    */

