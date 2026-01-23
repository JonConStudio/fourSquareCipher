/*
 * FOUR SQUARE CIPHER MENU CLASS
 * Jonathan Constantine G00485487
 */

package ie.atu.sw;

//import files to help the application run
import static java.lang.System.out;

import java.time.*; //import time functions should they be needed
import java.util.Scanner; // import the scanner tool to allow user input

public class Menu {
	
	// set keeprunning to the value of true so while loop allows an easy close
	private boolean keepRunning = true;
	private Scanner s;

	public Menu() {
		// use the scanner function to allow user input on the command line
		s = new Scanner(System.in);
	}

	// Start the menu set Keep running
	public void start() {
		
		//while keep running is true run the class and show the top meenu options, 
		//if keep running changes to false exit the programme. 
		while (keepRunning) {	
		
			// Load the menu (at the bottom of the page. 
			showOptions();

			/* 
			 * menu foundation taken from the student manager record
			 * planning on changing  'int' choice to 'char' choice to allow for letter or number menu options
			 *
			 */
			
			int choice = Integer.parseInt(s.next());
			switch (choice) {
			case 1 -> showFileMenu();				
			case 2 -> specifyOutput();
			case 3 -> enterCipherKey();
			case 4 -> encryptText();
			case 5 -> decryptText();
			case 6 -> optionExtraOne();
			case 9 -> keepRunning = false; // Change boolean keep running value to false & quit the program.
			default -> out.println("[ERROR] - Invalid Selection");
			}
		}
	
		/* 
		 * When keepRunning returns false, exit the application
		 * Thank them for running the program and do it all in red text
		 */
		
		out.println(ConsoleColour.RED_BRIGHT);
		out.println("(INFO) - This application will now close");
		out.println("(INFO) - Thank you for running the Four Square Cipher");
		out.println("(INFO) - Goodbye ");
	}
/*
	// Function to specific or select a text to be loaded into the encryption
	// setting .
	private void selectFileMenu() {
		
		showFileMenu();
		
		int choice = Integer.parseInt(s.next());
		switch (choice) {
		case 1 -> selectFile();				
		case 2 -> ();
		case 3 -> enterCipherKey();
		case 4 -> encryptText();
		case 5 -> decryptText();
		case 9 -> showOptions();
		default -> out.println("[ERROR] - Invalid Selection");
		}	
	

		return;

		
		
	}
*/
	//Select file options
	private void selectFile() {
		
		/* call on the select file function, when the menu returns to the main menu s
		 * select file should identify a validated text file that requires encoding. 
		 * VALIDATION WILL BE NEEDED.  
		 */
		SelectFile sf = new SelectFile();
		
		//load the file sub menu below TODO insert line code at the end
		String path = sf.showFileMenu(s);
	
	}
	// Function to set the naming convention of the encrypted text.
	private void specifyOutput() {
		return;
	}

	// Enter the key
	private void enterCipherKey() {
		return;
	}

	private void encryptText() {
		return;
	}

	private void decryptText() {
		return;
	}

	private void optionExtraOne() {
		return;
	}

	// funciton to run Print Progress for loading process (taken from the menu)
	private void printProgress(int i, int size) {
		// TODO Auto-generated method stub

	}

	
	
//DISPLAY THE MENU SYSTEM TO THE USER ADDED MY USER NAME 
	private void showOptions() {
		// You should put the following code into a menu or Menu class
		System.out.println(ConsoleColour.GREEN_BOLD_BRIGHT);
		System.out.println("************************************************************");
		System.out.println("*     ATU - Dept. of Computer Science & Applied Physics    *");
		System.out.println("*                                                          *");
		System.out.println("*       Encrypting Files with a Four Square Cipher         *");
		System.out.println("*                                                          *");
		System.out.println("*                ------------------------                  *");
		System.out.println("*                                                          *");
		
		//Start multi coloured line code - remove ln from println
		System.out.print("* ");
		System.out.print(ConsoleColour.WHITE);
		System.out.print("         JONATHAN CONSTANTINE ATU ID G00485487");
		System.out.print(ConsoleColour.GREEN_BOLD_BRIGHT);
		System.out.println("           *");   //return to print ln so an enter is placed at the end of the *
		
		//return to base green colour
		System.out.println("*                                                          *");
		System.out.println("************************************************************");
		System.out.println(ConsoleColour.WHITE);
		System.out.println("Please choose from the following options below:");
		System.out.println("(1) Specify Text File to Encrypt"); // [1-3] should all be part of a sequence
		System.out.println("(2) Specify Output File (default: ./out.txt)");
		System.out.println("(3) Enter Cipher Key");
		System.out.println("(4) Encrypt Text File");
		System.out.println("(5) Decrypt Text File");
		System.out.println("(?) Optional Extras...");
		System.out.println("(9) Quit");

		// Output a menu of options and solicit text from the user
		System.out.println();
		System.out.print(ConsoleColour.BLACK_BOLD_BRIGHT);
		System.out.print("Select Option [1-?]>");
		System.out.println();

		// You may want to include a progress meter in you assignment!
		System.out.print(ConsoleColour.YELLOW_BRIGHT); // Change the colour of the console text
		int size = 100; // The size of the meter. 100 equates to 100%
		for (int i = 0; i < size; i++) { // The loop equates to a sequence of processing steps
			printProgress(i + 1, size); // After each (some) steps, update the progress meter
			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} // Slows things down so the animation is visible
		}

	}
	
	// Menu to specify the file we want to laod 
	
	private void showFileMenu() {
		//confirm the option choice to the user with Print Line
		out.print(ConsoleColour.YELLOW_BRIGHT); // Change the colour of the console text
		out.println("(INFO) - SELECT A FILE");
		out.println("(INFO) - PLEASE CHOOSE FROM ONE OF THE OPTIONS BELOW");
		out.println("************************************************************");

		//tell them what information needed. 
		out.println("(1) List available texts:"); // [1-3] should all be part of a sequence
		out.println("(2) Input text location: ");
		out.println("(3) Enter URL Address: ");
		out.println("(9) Return to the main menu: ");
		out.print(ConsoleColour.BLACK_BOLD_BRIGHT);
		out.println("Please choose option 1-3 or 9 to return to the main menu  >");

	}

}
