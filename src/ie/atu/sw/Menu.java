/*
 * FOUR SQUARE CIPHER MENU CLASS
 * Jonathan Constantine G00485487
 */

package ie.atu.sw;

//import files to help the application run
import static java.lang.System.out;

import java.io.*;
import java.time.*; //import time functions should they be needed
import java.util.*; // import the scanner tool to allow user input

public class Menu {
	
	// set keeprunning to the value of true so while loop allows an easy close
	private boolean keepRunning = true;
	private Scanner s;

	private String selectedFilePath = null; // This is used to specify the file path used to pass from one menu to another. 

	// set the default file name to out.txt in the output folder. 
	// This variable can be changed in the menu and will be appended by the outputfile() function. 
	private String outputFileName = "./Output/out.txt";  
	
	//menu actions
	public Menu() {
		// use the scanner function to allow user input on the command line
		s = new Scanner(System.in);
	}

	//Menu function to stop, allow the function to be visible to other classes within this folder
	public void pressEnterToContinue() {
	    out.println(ConsoleColour.WHITE + "\nPress Enter to return to the menu...");
	    try {
	        System.in.read(); // Waits for any key press + enter
	    } catch (Exception e) {
	        // Fallback if System.in.read() has issues
	        s.nextLine(); 
	    }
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
			case 1 -> selectFile();				
			case 2 -> specifyOutput();
			case 3 -> enterCipherKey();
			case 4 -> encryptText();
			case 5 -> decryptText();
			
			// preview the file if this has been selected - the option won't be visible in the user menu if selected
			case 6 -> { if (selectedFilePath != null) {
							previewFile(selectedFilePath);
						} else {
							//Set error colour to red 
							out.print(ConsoleColour.RED_BRIGHT);
		    				out.println("[ERROR] No file selected yet. Please use Option 1 first.");
 		    				out.print(ConsoleColour.RESET); //reset the console colour from the red.
		        }
			}
		    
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

	
	//Select file options
	private void selectFile() {
		
		/* call on the select file function, when the menu returns to the main menu s
		 * select file should identify a validated text file that requires encoding. 
		 * VALIDATION WILL BE NEEDED.  
		 */
		SelectFile sf = new SelectFile();
		
		//load the file sub menu from SelectFile java class
		this.selectedFilePath = sf.showFileMenu(s);
	
	}

	// Function to set the naming convention of the encrypted text.
	private void specifyOutput() {

		SetOutput sout = new SetOutput();
		//set a string name fname to use to develop the final output file.
		String fname = null; //set this as blank to begin with
		try {
			fname = sout.setOutputFile(s);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} // Passing 'this' to allow the pause

			// Combine the set file name with the folder and .txt. appended 
			this.outputFileName = "./Output/" + fname + ".txt";
		}
	

	

	// Enter the key
	private void enterCipherKey() {
		return;
	}

	private void encryptText() {
		// Check that we have loaded a file into our application 
		if (selectedFilePath == null)	{
			
			//load the error message 
	        System.out.println(ConsoleColour.RED + "[ERROR] No file selected. Please use Option 1 first.");
	        return;  //head back to the previous menu options
	        
		}
	    	
	   
	    try {
	        // Call the FourSquare function 
	        FourSquare fs = new FourSquare();
	        // For now, using placeholders for keys - you'll link these to Option 3 later
	        fs.generateMatrix("KEYONE", "KEYTWO"); 

	        	        
	        // load the file for input from the selected file path. 
	        try (BufferedReader br = new BufferedReader(new FileReader(selectedFilePath));
	             
	        		// write the file to our specified output text file name.
	        		PrintWriter pw = new PrintWriter(new FileWriter(outputFileName))) {

	        	//print the line 
	            String line;
	            System.out.println(ConsoleColour.CYAN + "(INFO) Encrypting... Please wait.");

	            while ((line = br.readLine()) != null) {
	                // Encrypt the line
	                String encryptedLine = fs.encrypt(line);
	                // Write it to the output file
	                pw.println(encryptedLine);
	            }
	            //when the while loop concludes and is successful show the folowing message
	            System.out.println(ConsoleColour.GREEN_BRIGHT + "(SUCCESS) File encrypted to: " + outputFileName);
	        }
	    } catch (Exception e) {
	    	//otherwise encryption was incorrect, show the error message
	        System.out.println(ConsoleColour.RED + "[ERROR] Encryption failed: " + e.getMessage());
	    }
	    //use the enter to continue to return to the main menu.
	    pressEnterToContinue();
	    
	    
	    
	    
	}

	private void decryptText() {
		return;
	}

	private void optionExtraOne() {
		return;
	}

	// option to display the first few lines of text to confirm you have the right
	// file
	public void previewFile(String selectedPath) {

	    if (selectedPath == null) {
	        out.println(ConsoleColour.RED + "[ERROR] No file selected to preview.");
	        return; //return to previous funtion
	    }

		//use buffered reader to read the selected file from menu 1 
	    try (BufferedReader br = new BufferedReader(new FileReader(selectedPath))) {
		
	    	//change the console text to a light blue to highlight a new function from the menu select. 
	        out.print(ConsoleColour.CYAN); 
	        
	    	//console text to highlight the start of the text preview 
	        out.println("--- FILE PREVIEW ---");

	        for (int i = 0; i < 10; i++) {	//read the first 5 lines to check we're going to encode the five lines 
	            String line = br.readLine();
	            if (line != null) {         //if the string line is not empty 
	                out.println(line);		// print the line into console
	            } else {					// if the string line IS empty
	                break; 					// break/stop the loop 
	            }
	        }
	        out.println("--------------------");
	        out.print(ConsoleColour.GREEN_BOLD_BRIGHT);//reset the colour back to green
		    // Pause the console from returning to the menu
	        pressEnterToContinue();
	        
	    }			
	    // if the specified file has somehow disappeared from the folder after being loaded, load the error message
	    catch (FileNotFoundException e) {
	    	out.print(ConsoleColour.RED);
	    	out.println("[ERROR] File not found: " + selectedPath);
	    } catch (IOException e) { 		//if the reader can't read the message 
	        out.println(ConsoleColour.RED + "[ERROR] Problem reading file.");
	    }
 
	    //revert the text to bright green
	    out.print(ConsoleColour.GREEN_BOLD_BRIGHT);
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
		out.println(ConsoleColour.CYAN + "Selected Input: " + (selectedFilePath != null ? selectedFilePath : "[None]"));
		out.println(ConsoleColour.CYAN + "Selected Output: " + outputFileName);
		out.println(ConsoleColour.WHITE + "------------------------------------------------------------"); 
		
		System.out.println("************************************************************");
		System.out.println(ConsoleColour.WHITE);
		System.out.println("Please choose from the following options below:");
		System.out.println("(1) Specify Text File to Encrypt"); // [1-3] should all be part of a sequence
		System.out.println("(2) Specify Output File (default: ./out.txt)");
		System.out.println("(3) Enter Cipher Key");
		System.out.println("(4) Encrypt Text File");
		System.out.println("(5) Decrypt Text File");
		System.out.println("(6) Preview selected Text");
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
}
	// Menu to specify the file we want to laod 
	/* commenting out for backup in case this doesn't work when testing 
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
*/