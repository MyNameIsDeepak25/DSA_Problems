import java.util.*;
import java.lang.*;
public record Employee9(int id, String name,double salary){

   public static void main(String [] args){
   
     List<Employee9> list = Arrays.asList(
	 
	  new Employee9(1,"Dipak",75000.0),
	  new Employee9(2,"Rajesh",65000.0),
	  new Employee9(3,"Harish",55000.0)
	 
	 );
    
	list.stream().map(
	  e->new Employee9(
	    e.id,
		e.name,
		e.salary + 2000
	  
	  )
	
	).forEach(System.out::println);
   }

}