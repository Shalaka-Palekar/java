import java.util.*;
import java.util.stream.*;
import java.io.*;
class Test 
{
	public static void main(String[] args) throws FileNotFoundException
	{
		System.out.println("Stream.of====");
		Stream<Integer> stream1 = Stream.of(2,3,4,5,6,7);
		stream1.forEach(ele ->  System.out.println(ele));
		

		System.out.println("List<Integer> forEach====");

		List<Integer> stream2 = List.of(2,3,4,5,6,7);
		stream2.forEach(ele ->  System.out.println(ele));
		
		

		
		System.out.println("List forEach====");

		
		List.of(2,3,4,5,6,7).forEach(ele ->  System.out.println(ele));

		System.out.println("IntStream====");

		int[]  num = {2,3,4,5,6,7};
		IntStream intStream1 = Arrays.stream(num);
		intStream1.forEach(ele ->  System.out.println(ele));

		System.out.println("IntStream range====");


		IntStream intStreamRange = IntStream.range(2,7);
		intStreamRange.forEach(System.out::println);  //7 willl not be included as it is range
		


		System.out.println("Buffered Reader====");
	
		try(BufferedReader bReader = new BufferedReader(new FileReader("Text.txt"));){
			Stream<String> sStream = bReader.lines();
			sStream.forEach(ele ->  System.out.println(ele));
		}catch(Exception e){
			e.printStackTrace();
		}


		Stream<Integer> streamFilter = Stream.of(2,3,4,5,6,7);
		streamFilter.filter(ele -> ele%2 == 0)
			   .forEach(ele ->  System.out.println(ele));

	}
}
