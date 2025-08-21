package Package_1;

public class CarApp {
	public static void doActivity(Car ref) {
		ref.start();
		ref.stop();
		ref.refuel();
		     
				//  OR
		      
//		if(ref instanceof ElectronicCar) {
//			((ElectronicCar)(ref)).refuel();
//		}
//		else if(ref instanceof PetrolCar) {
//			((PetrolCar)(ref)).refuel();
//		}
//		else if(ref instanceof DiselCar) {
//			((DiselCar)(ref)).refuel();
//		}
	}
	public static void main(String args[]) {
		ElectronicCar ec=new ElectronicCar();
		doActivity(ec);
		PetrolCar pc=new PetrolCar();
		doActivity(pc);
		DiselCar dc=new DiselCar();
		doActivity(dc);
	}

}
