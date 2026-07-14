package shoping;

 class Product_items {
String Product_name;
int Product_price;
int quantity=1;
Product_items(String Product_name,int Product_price)
{
	this.Product_name=Product_name;
	this.Product_price=Product_price;
}

void set_Product_name(String Product_name)
{
	this.Product_name=Product_name;
}
void set_Product_price(int Product_price)
{
	this.Product_price=Product_price;
}

String get_Product_name()
{
	return this.Product_name;
}
public void setPrice(double price) {  // overloading write set_prouduct_price 
    this.Product_price = (int) price;
}

int get_Product_price()
{
	return this.Product_price;
}
 public int get_Quantity()
{
	return quantity;
}
 public void set_quantity(int quantity)
 {
	 this.quantity=quantity;
 }
 
}


