import java.util.*;
public class AverageOfNo
{
    static Scanner sc=new Scanner (System.in);
    double avg=0;
     public double average(double a,double b,double c)
    {
        avg=(a+b+c)/3;
        return avg;
    }
    public void display()
    {
        System.out.println("The average of three numbers is: "+avg);
 
    }
    public static void main(String[] args) {
        AverageOfNo ob = new AverageOfNo();
        System.out.println("Enter 3 numbers for average: ");
        double x=sc.nextInt();
        double  y=sc.nextInt();
        double  z=sc.nextInt();
        ob.average(x, y, z);
        ob.display();
        sc.close();
    }
}