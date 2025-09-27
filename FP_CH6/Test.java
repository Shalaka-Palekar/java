import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
class Test 
{
	public static void main(String[] args) 
	{
		System.out.println("Consumer==============>");

		Consumer<Integer> ci= System.out::println;
		
		Consumer<Double> cd= System.out::println;
		
		Consumer<String> cs= System.out::println;

		ci.accept(10);
		cd.accept(10.10);
		cs.accept("SP");

		System.out.println("\nSupplier==============>");
	

		Supplier<Integer> si= () -> 20;
		
		Supplier<Double> sd= () -> 20.20;
		
		Supplier<String> ss= () -> "SHalaka Palekar";

		System.out.println(si.get());
		System.out.println(sd.get());
		System.out.println(ss.get());

	   System.out.println("\nFunction==============>");

		Function<String, Integer> fs = s -> s.length();
		System.out.println(fs.apply("Swati"));

		Function<Integer, String> fi = s -> "Swati".substring(0,s);
		System.out.println(fi.apply(2));

		System.out.println("\nPredicate==============>");

		Predicate<String> ps = s -> s.length() > 0;
		System.out.println(ps.test(""));

		Predicate<Integer> pi = s -> s%2==0;
		System.out.println(pi.test(100));


		System.out.println("\nSum of Int array==============>");

		Function<int[], Integer> fii= ai -> {
			int sum = ai[0];
			for(int i=1; i < ai.length ; i++)
				sum += ai[i];
			return sum;
		};

		System.out.println(fii.apply(new int[]{10, 20, 30, 40}));


		Predicate<int[]> pii= ai -> {
		
			for(int i : ai)
				if(i%2 == 0)
				 return true;
				 
			
			return false;
			
		};

		System.out.println(pii.test(new int[]{11, 21, 31, 41}));


		Supplier<Student[]> supplierStudents= () -> {
		
			Student[] sarray=  new Student[] {
				new Student("Shalaka",1, "Java"),
				new Student("Swati",2, "Html"),
				new Student("Omkar",3, "CSS")
			};

			return sarray;


		};

		Student[] sarrays= supplierStudents.get();
		for(Student s:sarrays){
			System.out.println(s.toString());
		}



		Supplier<List<Student>> supplierStudentsAL= () -> {
				List<Student> saL= new ArrayList<Student>(  
			Arrays.asList(
				new Student("Shalaka",1, "Java"),
				new Student("Swati",2, "Html"),
				new Student("Omkar",5, "CSS")
			));

			return saL;


		};

		List<Student> sarraysAL= supplierStudentsAL.get();
		for(Student s:sarraysAL){
			System.out.println(s.toString());
		}


		Consumer<List<Student>> cStudentAL = al -> {
			int sum = 0;
			for(Student s:sarraysAL){
				sum += s.getSroll();
				System.out.println("getSroll=" + s.getSroll() );
			}
				System.out.println("sum=" + sum );

		};

		cStudentAL.accept(sarraysAL);

	}
}
