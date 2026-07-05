import java.util.*;
public class Circle {
    double r;
    static Scanner sc=new Scanner (System.in); 
    public double Circumference ()
    {
        return 2*Math.PI*r;
    }
    public void display()
    {
        System.out.println("Enter the radius of circle: ");
        r=sc.nextInt();
        System.out.println("The Circumference of the circle is: "+ Circumference());
        sc.close();
    }
    public static void main(String[] args) {
        Circle ob =new Circle();
        ob.display();
    }
    
}
