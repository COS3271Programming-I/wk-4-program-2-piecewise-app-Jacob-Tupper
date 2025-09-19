package piecewise_function_APP;

import java.util.Scanner;
import java.io.PrintStream;

public class PW_APP {
	static Scanner usin = new Scanner(System.in);
	
	public static void main(String[] agrs) {
		//Creating Variables and initialized
		PrintStream so = System.out;
		double x, output;
		x=0;
		output = 0;
		
		//Retrieving the user input
		so.println("Please enter x for the piecewise function\n"
				+ "x<0\tf(x) = 3x+7\n"
				+ "0\u2264x\u226410\tf(x) = x\u00b2+8\n"
				+ "x>10\tf(x) = x\u00b3-6x\u00b2\n"
				+ "x = ");
		x = usin.nextDouble();
		
		//Calculating the piecewise function
		if (x<0) {
			output = 3*x+7;
		}
		else if (x>=0 && x<= 10){
			output = Math.pow(x,2)+8;
		}
		else if (x>10) {
			output = Math.pow(x,3)-6*Math.pow(x,2);
		}
		else
			so.println("Error");
		
		//Sending the result out
		so.println("The resulting number is: " + output);
	}
}
