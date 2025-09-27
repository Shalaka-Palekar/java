class Test 
{
	public static void main(String[] args) 
	{
		Calc.calculate((int a, int b) -> {System.out.println("Addition"+ (a+b));});
		Calc.calculate((int a, int b) -> {System.out.println("Addition"+ (a-b));});
	}
}
