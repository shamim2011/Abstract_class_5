package Check_final_Abs_class;

final abstract public class Program1 {   // not posible an abstract class as final class

	final abstract void display1();   // Not possible Abstract method as final
	
	final void display2() {          // It is possible Abstract class contains final concreate method
		System.out.println("Inside display2");
	}
	
}
