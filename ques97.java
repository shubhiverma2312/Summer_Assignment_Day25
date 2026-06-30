import java.util.*;
class q97
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter size of 1st array:");
        int n1=sc.nextInt();
        int a1[]=new int[n1];
        System.out.println("Enter the elements of 1st array:");
        int i,c;
        for(i=0;i<n1;i++)
        {
            a1[i]=sc.nextInt();
        }
        System.out.print("Enter size of 2nd array:");
        int n2=sc.nextInt();
        int a2[]=new int[n2];
        System.out.println("Enter the elements of 2nd array:");
        for(i=0;i<n2;i++)
        {
            a2[i]=sc.nextInt();
        }
        int n3=n1+n2;
        int a3[]=new int[n3];
        for(i=0;i<n1;i++)
        {
            a3[i]=a1[i];
        }
        c=0;
        for(i=n1;i<n3;i++)
        {
            a3[i]=a2[c];
            c++;
        }
        System.out.println("THE MERGED ARRAY IS :-");
        for(i=0;i<n3;i++)
        {
            System.out.print(a3[i]+" ");
        }
    }
}