package shoping;
import javax.swing.DefaultListModel;
public class Bags_Model extends DefaultListModel {
	@SuppressWarnings("unchecked") 
	
	Bags_Model() {
		Product_items Hermes = new Product_items("Ring", 80);
		Product_items Chanel = new Product_items("Bracelet", 90);
		Product_items Dior = new Product_items("Bag chain", 30);
		Product_items Gucci = new Product_items("Necklace", 100);
		Product_items YSL = new Product_items("Earrings", 70);
		Product_items Prada = new Product_items("Brooch", 50);
		Product_items Louis_vuitton = new Product_items("Anklet", 60);
		Product_items Bottega_Veneta = new Product_items("Cufflinks", 70);
		Product_items tiara = new Product_items("Tiara", 120);
		addElement(Hermes);
		addElement(Chanel);
		addElement(Dior);
		addElement(Gucci);
		addElement(YSL);
		addElement(Prada);
		addElement(Louis_vuitton);
		addElement(Bottega_Veneta);
		addElement(tiara);
		addElement(new Product_items("backbag", 500));
		addElement(new Product_items("hand bag", 350));
		addElement(new Product_items("T-shirt", 200));
		addElement(new Product_items("Dress", 600));
		addElement(new Product_items("Skirt", 350));
		addElement(new Product_items("Leather shoes", 700));
		addElement(new Product_items("boots", 800));

	}
}

