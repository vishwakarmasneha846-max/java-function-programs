import java.util.Scanner;
public class CountNos {
    int Cp;// count positive nos.
    int Cn;// count negative nos.
    int Cz;// count no. of Zero
    int m;
    char choice;
    static Scanner sc= new Scanner(System.in);
    CountNos()
    {
        Cp=0;
        Cn=0;
        Cz=0;
        m=0;
    }
    
    public void calculate()
    {
        do
        {
          System.out.println("Enter the number ");
          m=sc.nextInt();
        
            if(m>0)
            {
                Cp++;
            }
            if(m<0)
            {
                Cn++;
             }
            if(m==0)
            {
                Cz=0;
            }
            System.out.print("Do you want to enter another number? (Y/N): ");
            choice = sc.next().charAt(0);

        }
        while (choice == 'Y' || choice == 'y');
        
    }
    public void display()
    {
       System.out.println("Positive numbers = " + Cp);

        System.out.println("Negative numbers = " + Cn);

        System.out.println("Zeros = " + Cz);
    }
    public static void main(String[] args) {
        CountNos ob=new CountNos();
        ob.calculate();
        ob.display();
    }
}
