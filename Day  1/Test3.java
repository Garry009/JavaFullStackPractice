import java.util.*;
import java.io.*;

public class Test3
{

	static void checkNum(int n)
		{
			if(n%2==0)
				{
					System.out.println("Even");
				}	
			else
				{
					System.out.println("Odd");
				}
		}

	static String palindrome(int n)
				{	int original=n;
					int reverse=0;
					while(n>0){
							int digit=n%10;
							reverse=reverse*10+digit;
							n/=10;
							}
					return original==reverse?"Palindrome":"Not Palindrome";
				}

	public static void main(String args[])
		{
			Scanner sc=new Scanner(System.in);
			int num=sc.nextInt();
			
			Test3 t=new Test3();
			t.checkNum(num);

			System.out.println("The given Number"+ num+" is "+palindrome(num));
			
			
		}
}