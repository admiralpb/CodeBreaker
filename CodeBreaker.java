package pb.games;

import java.util.Scanner;
import java.util.random.RandomGenerator;

public class CodeBreaker {

	private static String[] code;
	private static Scanner sc = new Scanner(System.in);
	private static boolean gameOn = true;
	private static boolean codeGuessed = true;	// "true" forces new code generation
	
	public static void main(String[] args) {
		// Game Loop
		while(gameOn) {
			
			if(codeGuessed) {
				//generate new random code, set codeGuessed to false
				makeNewCode(RandomGenerator.getDefault().nextInt(1,11));	// Code should be 1-10 digits (note... digits are repeatable)
				pout("A new code has been written of size "+code.length);
				//pout("Code Is:  "+java.util.Arrays.toString(code));		//4debug
				codeGuessed=false;
			}
			String x = getInput();
			if(x.equalsIgnoreCase("exit")) { pout(""); pout("Exiting..."); System.exit(0); };
			if(x.length() != code.length) { perr("Wrong size, try again"); }
			else {
			int green=0;
			int red=0;
			int yellow=0;
			for(int i=0;i<code.length;i++) {
				String v = code[i];
				if((x.charAt(i)+"").equalsIgnoreCase(v)) { green++; }
				else {
					if(x.contains(v)) { yellow++; }
					else { red++; }
				}				
			}
			if(green == code.length) { 
				pout("Congrats, you found it!!!!");
				codeGuessed=true;
			}
			else {
				pout("You're close...  "+green+" Correct  "+yellow+" Misplaced  "+red+" Incorrect");
			}
			}
		}
	}

	static void makeNewCode(int n) {
		code = new String[n];
		RandomGenerator rg = RandomGenerator.getDefault();
		for(int i =0;i<n;i++) {
			code[i] = rg.nextInt(10)+"";
		}
	}
	
	static String getInput() {
		pout("");
		pout("Make your guess...");
		return sc.next();
	}
	
	static void pout(Object o) { System.out.println(o); }
	static void perr(Object o) { System.err.println(o); }
}

