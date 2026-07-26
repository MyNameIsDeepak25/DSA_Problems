import java.util.*;

public class HighestElement{
	
	public static int getHighestElement(int [] a){
		
		int highest = a[0];
		
		for(int i=0;i<a.length;i++){
			
			if(highest<a[i]){
				highest=a[i];
				
			}
		}
		return highest;
	}
	
	public static void main(String [] args){
		
		
		
		System.out.println(getHighestElement(new int[]{12,13,45,16}));
		
		
		
	}
	
}