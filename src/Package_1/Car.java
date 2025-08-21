package Package_1;

abstract public class Car{
	void start() {
		System.out.println("Car is starting");
	}
	void stop(){
		System.out.println("Car is stoping");
	}
	
	abstract void refuel();
}
