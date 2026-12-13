import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
        int x=sc.nextInt();
        int cost;
        if(x<=20){
            cost=x*10;
        }
        else{
            cost=200+((x-20)/2)*5;
        }
        System.out.println(cost);
        }
	}
}