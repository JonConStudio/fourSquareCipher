/*
 * FOUR SQUARE CIPHER MENU CLASS
 * Jonathan Constantine G00485487
 */

package ie.atu.sw;

import java.io.*;

public class ReadWriteBytes {

	// The main method is throwing any IOExceptions that might happen during execution

	public static void main(String[] args) throws Exception {
		//wrap the source (a file) with a bridge (InputStreamReader) and buffer the characters
		BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream("elegy.txt")));
		
		FileWriter out = new FileWriter("elegy-copy.txt"); 		//Specifying the sink.
		String next; 											// Use buffering to read a link of text at a time from the file.
		while ((next = br.readLine()) !=null) {
			out.write(next); 									// Write out the next line of text to the character stream
			out.write("\n");									// Add a line break after each line of text. 
		}
		
		// IMPORTANT Closing any streams we are using! This could cause memory leaks  check all object variables (yellow itmes next blue text) 

				out.flush();
				out.close();
				br.close();
			}
	
	/*
	 * commenting out example one.
	 * 
	 * 
	 * public static void main(String[] args) throws Exception {
		FileInputStream in = new FileInputStream("elegy.txt"); 			// Specify a source to read bytes from
		FileOutputStream out = new FileOutputStream("elegy-copy.txt");	// Specify a sink to write to

		// Read a single byte at a time from the source and write it to the sink. A -1
		// means End of file (EOF).

		int next = 0;								// A Buffering would be more efficient
		while ((next = in.read() != -1)) { 			// As long as we haven't reached the end of the file, read the next byte
			out.write(next);
		}

		// IMPORTANT Closing any streams we are using! This could cause memory leaks

		out.flush();
		out.close();
		in.close();

	}

	 * 
	 */
	
}
