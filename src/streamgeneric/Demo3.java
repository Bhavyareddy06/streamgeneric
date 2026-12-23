package streamgeneric;
import java.util.*;
public class Demo3 {
	public static void main(String[] args) {
		List<String> names=Arrays.asList("java","python","spring");
		names.stream()
		.map(String::toUpperCase)
		.forEach(System.out::println);
	}

}
