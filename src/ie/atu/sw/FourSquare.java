/*
 * FOUR SQUARE CIPHER MENU CLASS
 * Jonathan Constantine G00485487
 */

package ie.atu.sw;

import java.io.*;		//import JAVA file handling 


public class FourSquare {
	
	//set key limitations to allow for verification and validation process. 
	public static final int MAX_KEY_SIZE = 100; // set the max key size to be 100 (I tried making it 25 but ran into compilation problems
	public static final int MIN_KEY_SIZE = 5; //  set the key size to be a minimum size of 5chars
	private String key = "" ;
	
	
	// Logic to create a unique 25-char string from a key (skipping J and duplicates)
	private String getSquareKey(String key) throws Exception {
	    String alphabet = "ABCDEFGHIKLMNOPQRSTUVWXYZ"; // No 'J'
	    
	    //run the validate key to check the length is within the parameter range
	    this.validateKey(key);
	    
	    // Check if the key is null, if it is, use an "" empty text. If it is not null use this key. 
	    //Convert it to uppercase and convert the char J to the CHAR I
	    	    key = key.trim().toUpperCase().replace("J", "I");
	    // create a new string which combines the string key and the string alphabet 
	    //to ensure we cover all letters needed  
	    String combined = key + alphabet;
	    //create a new string builder inside the function. 
	    StringBuilder sb = new StringBuilder();
	    
	    for (int i = 0; i < combined.length(); i++) {
	        char c = combined.charAt(i);
	        
	        // If char is not already in our builder, add it to the index, make sure that the length is -1 
	        // to account for position 0 in the stringbuilder 
	        if (sb.indexOf(String.valueOf(c)) == -1) {
	            //add the char to the end of the string/
	        	sb.append(c);
	        }
	    }
	    return sb.toString().substring(0, 25);
	}

	public void setKey(String key) throws Exception {
		this.validateKey(key);							   // check the key in the program is valid (line 23 )
		this.key = key.trim().toUpperCase(); // trims of any whitespace and converts the text to Uppercase

	}

	// test the key length
	private void validateKey(String key) throws Exception { // check the key, if there is anything wrong, throw an
															// exception
		if (key == null) {  // if the key is empty throw the error message below
			throw new Exception("FourSquare error: The key cannot be null");
		} else if (key.length() < MIN_KEY_SIZE || key.length() > MAX_KEY_SIZE) { // if the key length is less than 10 or
																					// over 100 characters throw the
																					// excpetion error
			throw new Exception(
					"FourSquare error: Keysize must be between " + MIN_KEY_SIZE + "and " + MAX_KEY_SIZE + " characters.");
		}
	}
	
	//validate the text. It would be pointless to try and run the program otherwise.
	private void validateText(String text) throws Exception {
		
		// if the string is empty throw an exception || error message
	    if (text == null || text.trim().isEmpty()) {
	        throw new Exception("FourSquare error: Please return to the main menu and select a file to encrypt.");

	    }
	}
	
	// sets up the char array to become a four quadrant matrix
	// Quadrants are TOP LEFT [0 - 4] [0 - 4], TOP RIGHT [0 -4] [5-9], 
	// BOTTOM LEFT[5-9][0-4], BOTTOMR RIGHT [5-9][5-9]
	
	// Top-Left 	(0-4, 0-4):		A - Z BUT NO J.
	// Top-Right 	(0-4, 5-9): 	First Cipher Key ALSO NO J
	// Bottom-Left	(5-9, 0-4): 	Second Cipher Key ALSO NO J
	// Bottom-Right (5-9, 5-9): 	A - Z BUT NO J 
	private char[][] matrix = new char[10][10]; 
												

	public void generateMatrix(String k1, String k2) throws Exception {
		// set the letters of the alphabet to be used in a string when generating the FourSquare Cipher
		// remove J from the alphabet. 
		String alphabet = "ABCDEFGHIKLMNOPQRSTUVWXYZ";
	    // Top Right Key 
		String tr_Key = getSquareKey(k1); // Top-Right
		// Bottom Left key 
	    String bl_Key = getSquareKey(k2); // Bottom-Left

	    
	    //to populate the matrix 
	    for (int i = 0; i < 25; i++) {
	        int r = i / 5;
	        int c = i % 5;

	        // Q1: Top-Left (Plaintext)
	        matrix[r][c] = alphabet.charAt(i);			// row 0, column 0
	        // Q2: Top-Right (Ciphertext Key 1)		
	        matrix[r][c + 5] = tr_Key.charAt(i);		// row 0 column 5
	        // Q3: Bottom-Left (Ciphertext Key 2)
	        matrix[r + 5][c] = bl_Key.charAt(i);		// row 5 column 0
	        // Q4: Bottom-Right (Plaintext)
	        matrix[r + 5][c + 5] = alphabet.charAt(i);	// row 5 column 5
	    }
	}
	
	//find 
	private int[] findPos(char target, int rowOffset, int colOffset) {
	    for (int r = rowOffset; r < rowOffset + 5; r++) {
	        for (int c = colOffset; c < colOffset + 5; c++) {
	            if (matrix[r][c] == target) {
	                return new int[]{r, c};
	            }
	        }
	    }
	    return null;
	}
/*
	public void loadKey(String file) throws Exception { 
	    ObjectInputStream in = new ObjectInputStream(new FileInputStream(new File(file)));
	    this.key = (String) in.readObject(); // Change (char[]) to (String)
	    in.close();
	}
	public void saveKey(String file) {
		// TODO Auto-generated method stub

	}
	

	/* ------------------------------
	 *    ENCRYPTION METHODS
	 * ------------------------------   
	 */
	public String encrypt(String plainText) throws Exception {
		validateText(plainText);								// validate the length of the text is correct
		return doCipher(plainText, true);
	}

	private String doCipher(String text, boolean encrypt) {
		// Sanitize: Uppercase, J -> I, remove non-letters
	    text = text.toUpperCase().replace("J", "I").replaceAll("[^A-Z]", "");
	    
	    // Check to see if the text length is even as we always need 2 characters for the encryption to work 
	    // if the length is not divisble by 2 ADD X to the end of the Sting.
	    if (text.length() % 2 != 0) text += "X";
	    
	    //create new stringbuilder to encrypt/decrypt the code  
		StringBuilder sb = new StringBuilder();

		
		for (int i = 0; i < text.length(); i += 2) {
		    char a = text.charAt(i);
		    char b = text.charAt(i + 1);

		    int[] posA, posB;

		    
		   // If we are encrypting a file then find the letters in the Top left and Bottom right Quadrants and 
		    
		    if (encrypt) {
		        posA = findPos(a, 0, 0); // Find in top left
		        posB = findPos(b, 5, 5); // Find in bottom right square
		        sb.append(matrix[posA[0]][posB[1]]); // provide location of the in top right square
		        sb.append(matrix[posB[0]][posA[1]]); // provide location in the bottom left square
		    
		    //for decryption, swap the quadrant logic around. Search for the text in the square key corners
		    } else {
		        posA = findPos(a, 0, 5); // Find in top right square
		        posB = findPos(b, 5, 0); // Find in bottom left square
		        sb.append(matrix[posA[0]][posB[1] - 5]); // provide char location of the letter in the top left
		        sb.append(matrix[posB[0] - 5][posA[1] + 5]); // provide char location of the letter in the bottom right
		    }
		}

		return sb.toString();
	}
/*
	private char getEncryptedCharacter(char key, char plain) { // function to set variables for string builder
		for (int row = 0; row < TABULA_RECTA.length; row++) { // loop over each row
			if (TABULA_RECTA[row][0] == key) { // if we find a loop with the correct value, store that and move to the
												// column variable
				for (int col = 0; col < TABULA_RECTA[row].length; col++) {
					if (TABULA_RECTA[0][col] == plain) {
						return TABULA_RECTA[row][col];
					}
				}
			}
		}

		return plain;
	}
*/	
	/*
	 *  ------------------------------
	 *    DECRYPTION METHODS
	 * ------------------------------   
	

	public String decrypt(String cipherText) throws Exception {
		validateText(cipherText);
		return doCipher(cipherText, false); // set
	}

	private char getDecryptedCharacter(char key, char cipher) { // function to set variables for string builder
		for (int col = 0; col < TABULA_RECTA[0].length; col++) {
			if (TABULA_RECTA[0][col] == key) {
				for (int row = 0; row < TABULA_RECTA.length; row++) {
					if (TABULA_RECTA[row][col] == cipher) {
						return TABULA_RECTA[row][0];

					}
				}
			}
		}

		return cipher;
	}
 */
	/* -----------------------------------
	 *    Saving and loading files / keys
	 * -----------------------------------   
	 */

	public void saveKey (String file) throws Exception{
		ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(new File(file)));
		out.writeObject(key);
		
		out.close();
		 
	}
	
	public void loadKey(String file) throws Exception{ 
		ObjectInputStream in = new ObjectInputStream(new FileInputStream(new File(file)));
	
		this.key = (String) in.readObject();
		
		in.close();
		
	}
	
	// PRINTING THE MATRIX for Validation on startup
	
	public void printMatrix() {
	    System.out.println(ConsoleColour.CYAN + "--- Four-Square Matrix (10x10) ---" + ConsoleColour.RESET);
	    for (int r = 0; r < matrix.length; r++) {
	        // Add a visual divider between the top and bottom halves
	        if (r == 5) System.out.println("-------------------------");
	        
	        for (int c = 0; c < matrix[r].length; c++) {
	            // Add a visual divider between the left and right halves
	            if (c == 5) System.out.print("| ");
	            
	            System.out.print(matrix[r][c] + " ");
	        }
	        System.out.println();
	    }
	}
	
	
}
