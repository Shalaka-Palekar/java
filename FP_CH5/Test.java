import java.util.function.Consumer;

class Test 
{
	public static void main(String[] args) 
	{
		
		Consumer<Integer>  intObj = value -> System.out.println("value"+value);
		Consumer<Double>  doubleObj = value -> System.out.println("value"+value);
		Consumer<String>  strObj = value -> System.out.println("value"+value);

		intObj.accept(10);
		doubleObj.accept(10.5);
		strObj.accept("Shalaka");

	
		System.out.println("=================================================");

		Consumer<Integer>  intObj1 = System.out::println;
		Consumer<Double>  doubleObj1 =  System.out::println;
		Consumer<String>  strObj1 = System.out::println;

		intObj1.accept(10);
		doubleObj1.accept(10.5);
		strObj1.accept("Shalaka");


		Consumer<int []>  intObj3 = value -> {

			for(int i=0; i<value.length ; i++){

				 System.out.println("value"+value[i]);
			}
		};

		intObj3.accept(new int[] {1,2,3,4,5});

		
	}
}
