package myproject;
import java.util.*;
public class scannerclassexample {
	public static void main(String args[]) {
		Scanner sc=new Scanner (System.in);
		System.out.println("enter a no");
		int a=sc.nextInt();
		System.out.println("enter a bool value");
		boolean b=sc.nextBoolean();
		System.out.println("enter a long no");
		long l=sc.nextLong();
		System.out.println("enter a string");
		String s=sc.next();
		sc.nextLine();
		System.out.println("enter a line");
		String nl=sc.nextLine();
		System.out.println("enter a double no");
		double d=sc.nextDouble();
		System.out.println("enter a float no");
		float f=sc.nextFloat();
		System.out.println("Inter"+ a);
		System.out.println("Boolean"+b);
		System.out.printf("Long %d\n String %s%n",l,s);
		System.out.println("Double: " + d); 
		System.out.println("float"+f);
	}
}
