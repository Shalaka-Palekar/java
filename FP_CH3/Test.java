class Test 
{
	public static void main(String[] args) 
	{
		

		StringOperation SOO1 =  str ->  System.out.println("lenght::" + str.length()); 
		SOO1.operation("Shalaka");

		StringOperation SOO2 = str ->  System.out.println("UpperCase::" + str.toUpperCase());
		SOO2.operation("Shalaka");

		StringOperation SOO3 =  str ->  System.out.println("LowerCase::" + str.toLowerCase()); 
		SOO3.operation("Shalaka");

		StringOperation SOO4 = str ->  System.out.println("Substring::" + str.substring(3,5)); 
		SOO4.operation("Shalaka");

		StringOperation SOO5 =  str ->  System.out.println("Substring::" + str.concat(" Bye")); 
		SOO5.operation("Shalaka");
	}
}
