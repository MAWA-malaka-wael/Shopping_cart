package shoping;
import javax.swing.*;

//import mainf.product;

import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class Shop {public static void main(String[] args) {
	
	//frame setup
	JFrame frame = new JFrame("Shopping Cart");
    frame.setSize(440, 350);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setLayout(new BorderLayout());
    
    //products list
    Product_painter painting=new Product_painter();
    JLabel l1=new JLabel("Products Corner");
    Bags_Model pmodel=new Bags_Model(); 
    JList products=new JList<>(pmodel);
    products.setCellRenderer(painting);
    JScrollPane ProductScroll=new JScrollPane(products);

    //create center panel
    JPanel centerPanel = new JPanel();
    centerPanel.setBackground(new Color(248, 226, 236));
    centerPanel.setLayout(null);
    
    //setup products lists in center panel
    centerPanel.add(l1);
    l1.setBounds(3, 0, 100, 40);
    centerPanel.add(ProductScroll);
    ProductScroll.setBounds(5, 40, 200, 220);
    
    //create cart list
    DefaultListModel<Product_items> cartModel = new DefaultListModel<>();
    JList<Product_items> cartList = new JList<>(cartModel);
    cartList.setCellRenderer(painting);
    
    //create adding button
    JButton addButton = new JButton("Add to Cart");
    addButton.setBounds(245, 160, 150, 30);
    centerPanel.add(addButton);
    //addbutton listener
    addButton.addActionListener(e->{
    	Product_items p=(Product_items) products.getSelectedValue();
    	if(p !=null) {
    		if(cartModel.contains(p)) {
    		p.set_quantity(p.get_Quantity()+1);
    		cartList.repaint(); 
    		} else {
    		cartModel.addElement(p);
    		}
    		products.clearSelection();
    	}
    });
    
    //create removing button
    JButton removeButton = new JButton("Remove from Cart");
    removeButton.setBounds(245, 200, 150, 30);
    centerPanel.add(removeButton);
    //removebutton listener
    removeButton.addActionListener(e->{
    	if(cartList.getSelectedValue()!=null) {
    		cartModel.removeElement(cartList.getSelectedValue());
    	}
    });
    
    //setup cart scrollpane
    JScrollPane cartScroll = new JScrollPane(cartList);
    centerPanel.add(cartScroll);
    cartScroll.setBounds(215, 40, 200, 100);
    JLabel l2=new JLabel("your cart");
    centerPanel.add(l2);
    l2.setBounds(215, 0, 100, 40);
    
    // create total button
    JLabel totalLabel = new JLabel("Total: 0 $");
    JButton totalButton = new JButton("Calculate Total");
    totalButton.addActionListener(e -> {
        double total = 0;
        for (int i = 0; i < cartModel.getSize(); i++) {
         Product_items p=cartModel.getElementAt(i);
         total+=p.get_Product_price()*p.get_Quantity();
        }
        totalLabel.setText("Total: " + total+" $");
    });
    
    //create clear button
    JButton clearButton = new JButton("Clear Cart");
    clearButton.addActionListener(e -> {
    	for (int i = 0; i < cartModel.getSize(); i++) {
    	    Product_items p = cartModel.getElementAt(i);
    	    p.set_quantity(1);
    	}
    	cartModel.clear();
    	products.repaint();
        totalLabel.setText("Total: $0");
    });
    //setup bottom panel
    JPanel bottomPanel = new JPanel();
    bottomPanel.add(totalButton);
    bottomPanel.add(clearButton);
    bottomPanel.add(totalLabel);
    
    //setup penels in frame 
    frame.add(centerPanel,BorderLayout.CENTER);
    frame.add(bottomPanel,BorderLayout.SOUTH);
    bottomPanel.setBackground(new Color(243, 198, 210));
    frame.setVisible(true);
}
}
