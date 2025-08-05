package myproject;
import java.util.*;
public class vowel_consonent {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Alphabet:");
		String alphabet=sc.nextLine();
		char ch = alphabet.charAt(0);
		if((ch>='A' && ch<='Z') || (ch>='a' && ch<='z')) {
			if(ch== 'a'|| ch=='A' || ch=='e' || ch=='E' || ch=='i' ||ch=='I' || ch=='o' || ch=='O' || ch=='u' || ch=='U') {
				System.out.println("vowel " + alphabet);
		}
		else {
			System.out.println("Consonent "+alphabet);
		}
		}
	}
}
