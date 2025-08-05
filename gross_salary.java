package myproject;
import java.util.*;
public class gross_salary {
	public static void main(String args[]) {
		Scanner sc=new Scanner (System.in);
		System.out.println("Emp ID:");
		long emp=sc.nextLong();
		System.out.println("Basic salary:");
		double bs=sc.nextDouble();
		System.out.println("HRA");
		float HRA=sc.nextFloat();
		System.out.println("DA");
		float DA=sc.nextFloat();
		System.out.println("PF");
		float PF=sc.nextFloat();
		double Gross=bs+(HRA*bs/100)+(DA*bs/100)-(PF*bs/100)+1000;
		System.out.println("Emp:"+emp);
		System.out.println("Basic salary "+bs);
		System.out.println("HRA:"+HRA);
		System.out.println("DA "+DA);
		System.out.println("PF "+PF);
		System.out.println("Gross salary:"+Gross);
	}
}
