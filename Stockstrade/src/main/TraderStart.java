package main;

import io.*;

public class TraderStart {

	public static void main(String[] args) {
		System.out.println("Programm Start");

		System.out.println("Aktuelles Argument");
		String blogName1 = String.join("", args);
		System.out.println(blogName1);

		System.out.print("\n");
		System.out.println(	"Geben sie die Programmauswahl ein." + 
							"\n" +
							"1 : Offline Trading" +
							"\n" +
							"2 :..." +
							"\n"+
							"3 : ..." +
							"\n");
		do {
			try {
				Eingabe input = new Eingabe();

				blogName1 = input.inputReturn();

				switch (blogName1) {
				case "1":

					System.out.println("Programm 1");

					break;

				default:
					System.out.println("Select right Number");
				}

			} catch (Exception e) {
				System.err.println(e + " Eingabe fehlgeschlagen");
			}
		} while (true);

	}
}
