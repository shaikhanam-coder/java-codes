//example of linear Search in 'array'

import java.util.*;

public class Main{
    public static int linearSearch(int numbers[] , int key){
        
        for(int i=0;i<numbers.length;i++){
            if(numbers[i]==key){
                return i;
            }
        }
        
        return -1;
        
    }
	public static void main(String[] args) {
	
	Scanner sc = new Scanner(System.in);
	
	int numbers[]={2,34,554,23,6,1,67,88,65,7};
	
	int key;
	System.out.print("enter the number : ");
	key = sc.nextInt();
	
	int index = linearSearch(numbers , key);
	
	if(index==-1){
	    System.out.print("not found");
	}else{
	    System.out.print("the key at index " + index);
	}
	
	}
}

// linear Search example by using String

import java.util.*;

public class Main{
    public static int linearSearch(String numbers[] , String key){
        
        for(int i=0;i<numbers.length;i++){
            if(numbers[i].equals(key)){
                return i;
            }
        }
        
        return -1;
        
    }
	public static void main(String[] args) {
	
	Scanner sc = new Scanner(System.in);
	
	String numbers[]={"apple" , "banana" , "mango" , "pineapple"};
	
	String key;
	System.out.print("enter the word : ");
	key = sc.next();
	
	int index = linearSearch(numbers , key);
	
	if(index==-1){
	    System.out.print("not found");
	}else{
	    System.out.print("the key at index " + index);
	}
	
	}
}

// to find the largest and smallest value from the array...

import java.util.*;

public class Main{
    public static int getlargest_getsmallest(int numbers[]){
        
        int largest=Integer.MIN_VALUE;
        int smallest=Integer.MAX_VALUE;
        
        for(int i=0;i<numbers.length;i++){
            if(largest<numbers[i]){
               largest=numbers[i];
            }
             if(smallest>numbers[i]){
               smallest=numbers[i];
            }   
            
        }
        System.out.println("the smallest number is " + smallest);
        return largest;
        
    }
	public static void main(String[] args) {
	
	Scanner sc = new Scanner(System.in);
	
	int numbers[]={2,4,6,8,5,38,65,3};
	
  System.out.print("the largest number is " + getlargest_getsmallest(numbers));
	}
}