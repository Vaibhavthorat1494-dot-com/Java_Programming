import java.util.Scanner;

class Arithmatic
{
    int Even(int iNo)
    {
        if(iNo % 2 == 0)
        {
            return 1;
        }
        else
        {
            return 0;
        }
    }
}

class program5
{
    public  static void main(String[] args) 
    {
        Scanner sobj = new Scanner(System.in);

        int i = 0;

        System.out.println("Enter the number: ");
        i = sobj.nextInt();
        
        Arithmatic aobj = new Arithmatic();
        int ret = aobj.Even(i);
        
        if(ret == 1)
        {
            System.out.println("The number is even.");
        }
        else
        {
            System.out.println("The number is odd.");
        }
    }
}