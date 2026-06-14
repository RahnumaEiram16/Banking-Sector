import java.util.Scanner;

class Switch1
{
    public static void main(String args[])
    {
        Scanner in = new Scanner(System.in);
        int choice, bal = 0, amount, with;
        
        System.out.println("Welcome to banking sector");
        System.out.println("1. View Balance");
        System.out.println("2. Deposit money"); // Fixed: changed .our to .out
        System.out.println("3. withdraw money");
        System.out.println("4. General Enquiry");

        System.out.println("Enter your choice");
        choice = in.nextInt();
        
        switch(choice)
        {
            case 1:
                System.out.println("Your balance is: " + bal);
                break;
                
            case 2:
                System.out.println("Please Enter the amount to deposit:");
                amount = in.nextInt();
                bal = bal + amount;
                System.out.println("Amount deposited successfully!!! new balance is =" + bal);
                break;
                
            case 3:
                System.out.println("Please Enter the amount to withdraw:");
                with = in.nextInt();
                if (with <= bal)
                {
                    bal -= with;
                    System.out.println("Amount withdrawn successfully");
                }
                else
                {
                    System.out.println("Insufficient balance");
                }
                break;
                
            case 4:
                System.out.println("For any enquiry, please contact our customer service.");
                break;
                
            default:
                System.out.println("Invalid choice");
        }
        
        in.close(); // Good practice to close the scanner resource
    }
}