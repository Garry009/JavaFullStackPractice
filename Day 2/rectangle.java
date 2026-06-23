/*write a java programn to create a class 
called rectangles with private instance, variables, lengths,and width.
provide public getter and setter methpods to access and modified these variables
*/

public class rectangle
{
    private double length, width;
    public String name="Gaurva";
    public rectangle()
    {
        this.setLength(2);
        this.setWidth(4);
    }

    public rectangle(double l,double w)
    {
        this.setLength(l);
        this.setWidth(w);
    }

    public double getLength()
    {
        return length;
    }

    public void setLength(double length)
    {
        this.length=length;
    }
     public double getWidth()
    {
        return this.width;
    }

    public void setWidth(double width)
    {
        this.width=width;
    }

    public void display()
    {
        System.out.println("Rectangle width="+this.getWidth());
        System.out.println("Rectangle length="+this.getLength());
    }


    public static void main(String ar[])
    {
        rectangle r1=new rectangle();
        r1.display();
        System.out.println(r1.length);
        rectangle r2=new rectangle(10,20);
        r2.display();
    }
}

