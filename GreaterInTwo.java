import java.util.*;
public class GreaterInTwo
{
    static Scanner sc=new Scanner (System.in); 
     public int GreaterOfTwo(int a ,int b)
    {
        return Math.max(a, b);
    }
    public void display()
    {
        System.out.println("Enter the two numbers number ");
        int m=sc.nextInt();
        int n=sc.nextInt();
        System.out.println("The greater among the two numbers is: "+ GreaterOfTwo(m, n));
        sc.close();
    }
    public static void main(String[] args) {
        GreaterInTwo ob = new GreaterInTwo();
        ob.display();
    }
}

