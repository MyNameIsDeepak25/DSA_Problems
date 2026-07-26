import java.util.*;

public class MoveZerosAtEnd{

 public static int[] moveTheZeros(int [] a){
 int index = 0;
 for(int num:a){
	 if(num!=0){
	a[index++] = num;
	 }
 }
 while(index<a.length){
	 
	 a[index++] = 0;
	 
 }
  return a;
 }
   
   public static void main(String [] args){
   
     System.out.println(
	 
	 Arrays.toString(
	  
	  moveTheZeros(
	  new int[] {
	  
	   1,0,2,3,0
	  
	  
	  }
	  
	 
	 
	 )
	 
	 )
	 
	 
	 );
   
   
   }
 
 
 }


