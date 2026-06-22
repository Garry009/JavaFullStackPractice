import java.util.*;
import java.io.*;

class Test5
{
	Test5()
		{
			System.out.println("Default constructor of Test5 Class");
		}
	Test5(int n)
		{
			this();
			System.out.println("Parameterised constructor of Test5 Class");
		}
}

public class Test4 extends Test5
{

	Test4()
		{
			this(10);
			System.out.println("Default constructor of Test4 Class");

		}

	Test4(int n)
		{	
			super(n);
			
			System.out.println("Para constructor of Test4 Class");

		}


	public static void main(String args[])
		{
			Test4 t=new Test4();
		}
}