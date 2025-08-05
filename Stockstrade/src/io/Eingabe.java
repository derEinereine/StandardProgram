package io;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Eingabe {

	public String inputReturn() {
		
		String s = null;
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try {
		s = br.readLine();
		
		}catch (IOException ioe) {
            ioe.printStackTrace();              
        } 
		return s;
	}
	
}
