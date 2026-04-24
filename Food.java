package online_food_delivery;

class Order{
	
	private String customerName;
	private String foodItem;
	private int quantity;
	private double pricePerItem;
	private double totalAmount;
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		if(customerName!=null && !customerName.isEmpty()) {
		this.customerName = customerName;}
		else {
			System.out.println("Invalid Name");
		}
	}
	public String getFoodItem() {
		return foodItem;
	}
	public void setFoodItem(String foodItem) {
		if(foodItem!=null && !foodItem.isEmpty()) {
		this.foodItem = foodItem;}
		else {
			System.out.println("Food Item is Empty");
		}
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		if(quantity>=1) {
		this.quantity = quantity;}
		else {
			System.out.println("Invalid Quantity");
		}
	}
	public double getPricePerItem() {
		return pricePerItem;
	}
	public void setPricePerItem(double pricePerItem) {
		if(pricePerItem>=50) {
		this.pricePerItem = pricePerItem;}
		else {
			System.out.println("Invlaid Price");
		}
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	Order(){
		customerName="Guest";
		foodItem="Not Selected";
		quantity=0;
		pricePerItem=0;
		totalAmount=0;
	}
	Order(String customerName, String foodItem, int quantity, double pricePerItem){
		setCustomerName(customerName);
		setFoodItem(foodItem);
		setQuantity(quantity);
		setPricePerItem(pricePerItem);
	}
	void calculateBill() {
		totalAmount=quantity*pricePerItem;
		System.out.println("Customer toatl bill Amount:"+totalAmount);
	}
	void displayOrder() {
		System.out.println("------------Order Summery--------------");
		System.out.println("Customer name is:"+customerName);
		System.out.println("food Item is:"+foodItem);
		System.out.println("Quantity is:"+quantity);
		System.out.println("Price Per Item is:"+pricePerItem);

	}
}

public class Food {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Order o=new Order();
		o.setCustomerName("Jayshree");
		o.setFoodItem("Pani-Puri");
		o.setQuantity(1);
		o.setPricePerItem(50);
		
		o.displayOrder();
		o.calculateBill();
		System.out.println();
		
		Order o1=new Order("Jayshree","Pizza",2,100);
		o1.displayOrder();
		o1.calculateBill();
		

	}

}
