/*
 * FOUR SQUARE CIPHER 
 * TEXT PARSER CLASS
 * 
 * Jonathan Constantine G00485487
 */

package ie.atu.sw;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;

public class Parser {

	//buffered reader
	public void parse(String file) throws Exception{
		BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
		
		String line; 
		while (br.readLine() != null)
	
		br.close();
		}
	
	//read the file 
	public static void main(String[] args) throws Exception {
		new Parser().parse("selectedFile");
	}
	
}
