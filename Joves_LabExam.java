package LABEXAM;

import java.lang.reflect.Array;
import java.util.ArrayDeque;
import java.util.Scanner;

public class Joves_LabExam {
	
	private static ArrayDeque<Item> warehouseStack = new ArrayDeque<>();
	private static ArrayDeque<Truck> truckQueue = new ArrayDeque<>();
	static Scanner scan = new Scanner(System.in);

	public static void main(String[] args) {
		
		while (true) {
		System.out.println();
		System.out.println("=== Warehouse Loading System === \n" +
						   " [1] Store item (push) \n" +
						   " [2] View warehouse stack\n" +
						   " [3] Register arriving truck (enqueu) \n" +
						   " [4] View waiting trucks \n" +
						   " [5] Load next trucks (pop item + poll truck)\n" +
						   " [0] Exit \n" );
		System.out.print("Enter your choice here: ");
		int choice = scan.nextInt();	
		
		
		switch (choice) {
		
		case 1:
			storeItem();
			break;
		case 2:
			viewWarehouseStack();
			break;
		case 3: 
			registerArrivingTruck();
			break;
		case 4:
			viewWaitingTrucks();
			break;
		case 5:
			loadNextTruck();
			break;
		case 0:
			System.out.println("Ends the program... Ma'am pasara ko malouy ka pobre kaymi ");
			System.exit(0);
			break;
		default:	
			System.out.println("Invald choice please enter 0 - 5 only! ");
			
		}
		}
		
		
	}
	
	public static void storeItem() {
		scan.nextLine();
		
		System.out.print("Enter code: ");
		String code = scan.nextLine();
		System.out.print("Enter name: ");
		String name = scan.nextLine();
		System.out.print("Enter quantity: ");
		int quantity = scan.nextInt();
		
		Item item = new Item(code, name, quantity);
		warehouseStack.push(item);
		System.out.println(code + " | " + name + " |" + "qty" + quantity + "  Item added successfully! ");
	
	}
	
	public static void viewWarehouseStack() {
		if (warehouseStack.isEmpty()) {
			System.out.println("Warehouse is empty!");
			
		} else {
			System.out.println();
			System.out.println("Top ->");
			for(Item items : warehouseStack) {
				System.out.println(items);
			}
			System.out.println("<- Bottom");
			System.out.println();
		}
		
	}
	
	public static void registerArrivingTruck() {
		scan.nextLine();
		System.out.print("Enter plate: ");
		String plate = scan.nextLine();
		System.out.print("Enter driver: ");
		String driver = scan.nextLine();
		
		Truck truck = new Truck(plate, driver);
		truckQueue.add(truck);
		System.out.println("Truck plate: " + plate);
		System.out.println("Driver name: " + driver);
		System.out.println("Registered: " + plate + " | " + driver);
		
	}
	
	public static void viewWaitingTrucks() {
		if (truckQueue.isEmpty()) {
			System.out.println("Register arriving truck is empty! ");
		} else {
			System.out.println();
			System.out.println("FRONT -> ");
			for(Truck truck : truckQueue) {
				System.out.println(truck);
			}
			System.out.println("<- BUTTOM");
			System.out.println();
		}
	}
	
	public static void loadNextTruck() {
		if (warehouseStack.isEmpty() && truckQueue.isEmpty()) {
			System.out.println("WarehouseStack or truckQueue is empty! ");
		} else {
			
			Item whs = warehouseStack.pop();
			Truck truck = truckQueue.poll();
			
			System.out.println("Loaded: " + whs + " -> " + truck );
			System.out.println("Remaining items in warehouse: " + warehouseStack.size());
			System.out.println("Remaining trucks waiting: " + truckQueue.size());
			
			
		}
	}
	
	

}
