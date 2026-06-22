import java.util.*;
import java.io.*;

public class Test2
{
	public static void main(String args[])
		{
			Scanner sc=new Scanner(System.in);
			
			int num=sc.nextInt();
			String s= num%2==0?"Even":"Odd";
			System.out.println("Number is "+s);
		}
}