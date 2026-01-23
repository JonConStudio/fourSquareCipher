/*
 * FOUR SQUARE CIPHER MENU CLASS
 * Jonathan Constantine G00485487
 */

package ie.atu.sw;

import java.io.*;		//import JAVA file handling 


public class FourSquare {
	
	//set key limitations to allow for verification and validation process. 
	public static final int MAX_KEY_SIZE = 100; // set the key size to be a max size of 100 chars
	public static final int MIN_KEY_SIZE = 10; // set the key size to be a minimum size of 10 chars
	private char[] key = null;
	
	// sets up the char array to become a four quadrant matrix
	// Quadrants are TOP LEFT [0 - 4] [0 - 4], TOP RIGHT [0 -4] [5-9], 
	// BOTTOM LEFT[5-9][0-4], BOTTOMR RIGHT [5-9][5-9]
	private char[][] matrix = new char[10][10]; 
												

	// set the letters to be used when generating the FourSquare Cipher
	private char [] letters = { 
			'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'
	};

	
	
	
	//
	private String key1;
	private String key2;

	//
	public String encrypt(String s) {
		return "rfctvygbuhnjkml";
	}

	public String decrypt(String s) {
		return "The Quick brown fox";
	}

	public void loadKey(String keyFile) {
		// TODO Auto-generated method stub

	}

	public void saveKey(String keyFile) {
		// TODO Auto-generated method stub

	}
}
