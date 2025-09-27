class Test 
{
	public static void main(String[] args) 
	{
		

		
/*
		StringOperation SOO2 =  String::toUpperCase;
		System.out.println(SOO2.operation("Shalaka"));

		StringOperation SOO3 =  String::toLowerCase; 
		System.out.println(SOO3.operation("Shalaka"));*/

	/*	StringOperation SOO4 =  str ->  {return str.substring(3,5);}; 
		System.out.println(SOO4.operation("Shalaka"));*/

	/*	StringOperation<String> SOO5 =  "Bye "::concat;
		System.out.println(SOO5.operation("Shalaka"));*/

			StringOperation<String> SOO6 =  System.out::println;
		SOO6.operation("Shalaka .................");


		Calculation<Integer> C1= s -> { return 10; };
		int a =  C1.operation(15);

		System.out.println("number" + a);

	}
}
