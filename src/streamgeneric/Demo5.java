package streamgeneric;
import java.util.*;
public class Demo5 {
	public static void main(String[] args) {
		List<Integer> number=Arrays.asList(9,1,4,5,7,8,3,5);
		number.stream()
		.sorted()
		.forEach(System.out::println);
		System.out.println("\n");
		number.stream()
		.sorted(Comparator.reverseOrder())
		.forEach(System.out::println);
	}
}
