* * * * * 
*       * 
*       *   by simple java ...
* * * * * 

answer:

import java.util.*;

public class Main{
    public static void main(String args[]){
        
        Scanner sc= new Scanner(System.in);
        
        int r,c;
        
        System.out.print("enter the number of row:");
        r=sc.nextInt();
        
        System.out.print("enter the number of column:");
        c=sc.nextInt();
        
        for(int i=1;i<=r;i++){
            for(int j=1;j<=c;j++){
                if(i==1 || i==r || j==1 || j==c){
                System.out.print("* ");
            }else{
                System.out.print("  ");
            }
            
        }
         System.out.println();
        }
        
    }
}

* * * * * 
*       * 
*       * 
* * * * * ...by using function

import java.util.*;

public class Main{
    
    public static void hollow_rectangle(int r,int c){
        
        for(int i=1;i<=r;i++){
            for(int j=1;j<=c;j++){
                if(i==1||i==r || j==1 || j==c){
                System.out.print("* ");
            }else{
                System.out.print("  ");
            }
            }
            
            System.out.println();
        }
        
    }
    public static void main(String args[]){
        
       Scanner sc = new Scanner(System.in);
       
       int r,c;
       
       System.out.print("enter the number of row: ");
       r=sc.nextInt();
       
       System.out.print("enter the number of column: ");
       c=sc.nextInt();
       
       
       hollow_rectangle(r,c);
       
    }
}

