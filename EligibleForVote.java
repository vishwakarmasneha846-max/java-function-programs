import java.util.Scanner;
public class EligibleForVote {
    int age;
    static Scanner sc=new Scanner(System.in);
    EligibleForVote()
    {
        age=0;
    }
    public void input()
    {
        System.out.println("Enter the age of a person");
        age=sc.nextInt();
    }
    public boolean eligibility()
    {
        if(age>18)
        {
            return true;
        }
        else 
        {
            return false;
        }
    }
    public void display()
    {
        if(eligibility()==true)
        {
            System.out.println("The person is eligible to vote.");
        }
        else
        {
            System.out.println("The person is not eligible to vote.");
        }
    }
    public static void main(String[] args) {
        {
            EligibleForVote ob=new EligibleForVote();
            ob.input();
            ob.display();
        }
    }
    
}
