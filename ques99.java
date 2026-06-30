import java.util.*;
import java.util.Arrays;
class q99
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number of names : ");
        int n=sc.nextInt();
        String names[]=new String[n];
        int i;
        System.out.println("Enter the names :-");
        for(i=0;i<n;i++)
        {
            names[i]=sc.next(); 
        }
        Arrays.sort(names);
        for(i=0;i<n;i++)
        {
            System.out.print((names[i])+" "); 
        }
    }
}