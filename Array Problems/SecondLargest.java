public class SecondLargest{


public static int getSecondLargest(int [] a){
    int largest = Integer.MIN_VALUE;
	int secondLargest = Integer.MIN_VALUE;
	
	for(int num:a){
	
	   if(num>largest){
	       secondLargest = largest;
		   largest = num;
	     
	   
	   }else if(num>secondLargest && num!=largest){
	      secondLargest = num;
	   }
	
	}
  return secondLargest;

}
public static void main(String [] args){
	
	System.out.println(getSecondLargest(new int[] {1,2,3,4,5}));
	
	
	
}


}