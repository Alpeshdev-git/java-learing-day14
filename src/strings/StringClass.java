package strings;

public class StringClass implements StringOperation {
         
	 public void reverse(String str)
	 {
		 int j=str.length()-1;
		 String str2="";
		 while(j>=0)
		 {
			 str2+=str.charAt(j);
			 j--;
		 }
		 System.out.println(str2);
	 }
	public void toUppercase(String str)
	 {
		 str.toUpperCase();
		 System.out.println(str);
	 }
	 public int length(String str)
	 {
		 return str.length();
	 }
	public boolean isPalindrome(String str)
	 {
		 int j=str.length()-1;
		 String str2="";
		 while(j>=0)
		 {
			 str2+=str.charAt(j);
			 j--;
		 }
		 if( str.equals(str2))
		 {
			 return true;
		 }
		 else
		 {
			 return false;
		 }
	 }
	public String append(String str1,String str2)
	{
		return str1.concat(str2);
	}
}
