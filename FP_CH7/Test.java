import java.util.*;
import java.util.stream.*;
import java.io.*;
class Test 
{
	public static void main(String[] args) throws FileNotFoundException
	{
		System.out.println("Stream.of====");

		List<Student> sList = List.of(
			new Student("Shalaka",1, "Java"),
			new Student("Swati",2, "Html"),
			new Student("Omkar",3, "CSS")		
		);

		System.out.println("=============");
		sList.stream()
			 .forEach(System.out::println); 
	

		System.out.println("=============");
		sList.stream()
			 .filter(student ->  student.getCourse().equals("Java"))
			 .forEach(System.out::println); 


		System.out.println("=============");
		sList.stream()
			 .filter(student ->  student.getSroll() < 3)
			 .forEach(System.out::println); 



     	System.out.println("=============");

		List<Object> oList = Arrays.asList(2,"Shalaka",6,"Omkar",9,"Swati");

		oList.stream()
			 .filter(ele -> ele instanceof String)
			 .forEach(ele -> System.out.println(ele.toString()));  

		System.out.println("============="); //above example using map. I can apply string methods


		List<Object> oSList = List.of(2,"Shalaka",6,"Omkar",9,"Swati"); //Arrays.asList() is till Java v8, List.of added in Java v9

		oSList.stream()
			 .map(ele -> ele.toString())
			 .forEach(ele -> System.out.println(ele.length())); 

		System.out.println("============="); 		
		oSList.stream()
			 .map(ele -> ele.toString()+5)
			 .forEach(ele -> System.out.println(ele)); 

		System.out.println("============="); 
		oSList.stream()
			 .map(ele -> 5)
			 .forEach(ele -> System.out.println(ele)); 

		System.out.println("============="); 
		List<List<String>> oSLList = List.of(List.of("a","b"),List.of("c","d"),List.of("e","f")); 
		oSLList.stream()
			  .flatMap(ele -> ele.stream())
			  .forEach(ele -> System.out.println(ele));




	}
}
