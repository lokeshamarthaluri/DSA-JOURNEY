import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
        Scanner sc=new Scanner(System.in);
        int T=sc.nextInt();
        while(T-->0){
            int N=sc.nextInt();
            if(N%3==0){
                System.out.println(0);
            }
            else{
                int next5=((N/5)+1)*5;
                if(next5%3==0||(N+1)%3==0){
                    System.out.println(1);
                }
                else{
                    System.out.println(2);
                }
                            }
        }
	}
}