package LABEXAM;

public class Item {
	
	String code;
	String name;
	int quantity;
	
	public Item(String code, String name, int quantity) {
		this.code = code;
		this.name = name;
		this.quantity = quantity;
			
	}
	public String toString() {
		return code + " | " + name + " | " + "qty" + quantity;
		
	}

}
