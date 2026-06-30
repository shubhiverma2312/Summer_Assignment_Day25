import java.util.*;
class q100
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number of words");
        int n=sc.nextInt();
        String word[]=new String[n];
        System.out.println("Enter the words :-");
        int i,j;
        String t;
        for(i=0;i<n;i++)
        {
            word[i]=sc.next();
        }
        for(i=0;i<n;i++)
        {
            for(j=i+1;j<n;j++)
            {
                if(word[i].compareTo(word[j])>0)
                {
                    t=word[i];
                    word[i]=word[j];
                    word[j]=t;
                }
            }
        }
        for(i=0;i<n;i++)
        {
            System.out.print((word[i])+" ");
        }
    }
}