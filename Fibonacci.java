import java.util.*;
public class Fibonacci {
    static int n;
    int first=0;
    int second=1;
    public void display()
    {
        System.out.println("Fibonacci Series: ");
        for(int i=1;i<=n;i++)
        {
            System.out.print(first + " ");
             int next = first + second;
            first = second;
            second = next;
        }
    }
    public static void main(String[] args) {
        {
            Fibonacci ob = new Fibonacci();
            Scanner sc= new Scanner(System.in);
            System.out.print("Enter the number of terms: ");
             n = sc.nextInt();
             ob.display();
             sc.close();
        }
    }
    
}
