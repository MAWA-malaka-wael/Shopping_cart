package shoping;
import java.awt.*;
import javax.swing.*;
public class Product_painter extends JLabel implements ListCellRenderer{
	Product_painter()
	{
		this.setOpaque(true);
	}
	@Override
	public Component getListCellRendererComponent(JList list, Object value, int index, boolean isSelected,
			boolean cellHasFocus) {
		Product_items items=(Product_items)value;
		if(items.get_Quantity()>1)
		this.setText(items.get_Product_name()+" x"+items.get_Quantity()+" -Price:"+items.get_Product_price()+" $");
		else
		this.setText(items.get_Product_name()+" -Price:"+items.get_Product_price()+" $");
		if(isSelected)
		{
			this.setBackground(Color.black);
			this.setForeground(Color.WHITE);
		}
		if(!isSelected)
		{
			this.setBackground(Color.WHITE);
			this.setForeground(Color.black);
		}
		if(cellHasFocus)
		{
			setBorder(BorderFactory.createLineBorder(Color.RED));
		}
		else
		{
			setBorder(BorderFactory.createEmptyBorder());
		}
	 
		return this;
	}

}
	
