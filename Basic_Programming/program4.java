import java.util.Scanner;

class Arithmetic
{
int Addition(int a, int b)
{
    int ans = 0;
    ans = a + b;
    return ans;
}
}

class program4
{
    public static void main(String args[])
    {
        Scanner sobj = null;
        sobj = new Scanner(System.in);
        int a = 0;
        int b = 0;
       

        System.out.println("Enter the First Number : ");
        a = sobj.nextInt();
        System.out.println("Enter the Second Number : ");
        b = sobj.nextInt();
       
        Arithmetic obj = new Arithmetic();
        int ret = obj.Addition(a, b);
        System.out.println("Addition is : "+ret);

    }
}
       