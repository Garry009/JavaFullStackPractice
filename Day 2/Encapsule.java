public class Encapsule
{
    private int pin;
    public String accountHolderName;
    private double accountBalance;

    public Encapsule(String name,int pin,double accountBalance)
    {
        this.setPin(pin);
        this.accountHolderName=name;
        this.setAccountBalance(accountBalance);
    }
    public int getPin()
    {
        return this.pin;
    }
    public void setPin(int pin)
    {
        this.pin=pin;
    }
    public double getAccountBalance()
    {
        return this.accountBalance;
    }
    public void setAccountBalance(double accountBalance)
    {
        this.accountBalance=accountBalance;
    }

    public void display()
    {
        System.out.println("Name="+this.accountHolderName);
        System.out.println("Account Balance="+this.getAccountBalance());
        System.out.println("Pin"+this.getPin());
    }

    public static void main(String args[])
    {
        Encapsule e=new Encapsule("Gaurav",2909,1000);

        e.display();

    }
}