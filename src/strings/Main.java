package strings;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		System.out.println("Enter the String :");
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		String str1=sc.next();
		StringOperation s=new StringClass();
		s.reverse(str);
		System.out.println("the length is :"+s.length(str));
		System.out.println("the concantination of string is :"+s.append(str,str1));
        if(s.isPalindrome(str))
        {
        	System.out.println("yes it is palindrome");
        }
        else
        {
        	System.out.println("No  it is not palindrome");
        }
	}

}
