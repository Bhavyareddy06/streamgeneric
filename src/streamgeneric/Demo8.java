package streamgeneric;
import java.util.function.Consumer;
public class Demo8{
	static void display(String name) {
		System.out.println(name);
	}
public static void main(String[] args) {
	Consumer<String> c=Demo8::display;
	c.accept("java");
}
}
