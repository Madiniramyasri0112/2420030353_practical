package myproject;
import java.util.*;
public class palindrome {
	public static void main(String[] args) {
        //StringBuilder sb=new StringBuilder();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String str=sc.nextLine();
        StringBuilder sb=new StringBuilder(str);	
        sb.reverse();
        if(str.contentEquals(sb))
        	System.out.println("String is palindrome");
        else
        	System.out.println("String is not palindrome");
        
    }
}
