import java.util.*;
public class SumOfOddNo
{
    static Scanner sc=new Scanner (System.in);
    static int m;//limit of number
    int osum=0;// store sum of odd NOs;
     public int SumOfOdd(int a )
    {
        for(int i=1;i<=a;i++)
        {
            if(i%2!=0)
            {
                osum+=i;
            }
        }
        return osum;
    }
    public void display()
    {
        System.out.println("The sum of all odd numbers between 1 to "+ m +" is: " + osum);
 
    }
    public static void main(String[] args) {
        SumOfOddNo ob = new SumOfOddNo();
        System.out.println("Enter the limit of number ");
        m=sc.nextInt();
        ob.SumOfOdd(m);
        ob.display();
        sc.close();
    }
}
