import java.util.Scanner;

class program6 {
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int i = sobj.nextInt();

        if (i % 2 == 1)
        {
            System.out.println(i + " is an odd number.");
        }
        else
        {
            System.out.println(i + " is not an odd number.");
        }
    }
}