import java.util.*;
public class Power {
    static int x,y;
    static Scanner sc= new Scanner(System.in);
    public void pow(double a, double b)
    {
    System.out.println("the value of one number raised to the power of another is: "+ Math.pow(a, b));

    }   
    public static void main(String[] args) {
        Power ob = new Power();
        System.out.println("Enter one number: ");
        x=sc.nextInt();
        System.out.println("Enter second number: ");
        y=sc.nextInt();
        ob.pow(x, y);
    }
}
