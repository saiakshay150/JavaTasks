package mypackage;
import java.util.*;
public class ReverseString {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string to be reversed: ");
		
		String str=sc.nextLine();
		String reverse="";
		
		for (int i=str.length() -1;i>=0;i--) {
		reverse +=str.charAt(i);
		}
		System.out.println("original:" + str);
		System.out.println("reverse:" +reverse);
		sc.close();
	
	}
}
