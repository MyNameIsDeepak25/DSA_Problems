import java.util.*;

public class RemoveDuplicates{

  public static int[] removeDuplicates(int [] a){
  
    Set<Integer> h1 = new HashSet<>();
	
	for(int num:a){
		h1.add(num);
		
	}
	int [] result = new int[h1.size()];
	int index = 0;
	for(int num:h1){
		
		result[index++] = num;
	}
    return result;
  }

  public static void main(String [] args){
	  System.out.println(Arrays.toString(removeDuplicates(new int[]{1,2,2,3,4,5})));
	int[] result =  Arrays.stream(new int[]{1,2,2,3,4,5}).distinct().toArray();
	
	System.out.println(Arrays.toString(result));
	  
  }
}