import java.util.*;
public class Reverse{
  
  public static int[] returnReversed(int [] a){
   
    int left = 0;
    int right = a.length-1;
   
   while(left<right){
	   int temp = a[left];
	   a[left] = a[right];
	   a[right] = temp;
	   
	   left++;
	   right--;
	   
   }   
   return a;
  }
  
  public static void main(String [] args){
	  
	  System.out.println(Arrays.toString(returnReversed(
	  new int[] {
		  
		  1,2,3,4,5
		  
	  }
	  
	  )));
  }

}