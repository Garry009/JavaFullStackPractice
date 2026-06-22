import java.util.*;
import java.io.*;

public class Test
{
	public static void main(String args[])
		{
			Scanner sc=new Scanner(System.in);
			
			String s=sc.nextLine();
			if(s.charAt(1)==s.charAt(s.length()-2))
				{
					System.out.println("Second charactrer="+s.charAt(1)+" & second last Character="+s.charAt(s.length()-2)+" Is Same");
				}
		}
}