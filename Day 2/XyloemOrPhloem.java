public class XyloemOrPhloem
{
    public static void main(String s[])
    {   int num=1234,sumFL=num%10,sumMid=0; 
        for(num=num/10;num>10;num/=10){ 
            sumMid+=num%10;}
            sumFL+=num;
        System.out.println(sumFL==sumMid?"Xyloem":"Phloem"); 
}
}