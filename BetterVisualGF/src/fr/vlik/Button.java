package fr.vlik;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Rectangle;

import javax.swing.AbstractButton;
import javax.swing.JButton;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.metal.MetalButtonUI;

public class Button extends JButton {

	private static final long serialVersionUID = 1L;
	
	public Button(String label) {
		super(label);
		setEnabled(true);
		
		this.setUI(new MetalButtonUI() {
			@Override
		    protected Color getDisabledTextColor() {
		        return new Color(175, 0, 0);
		    }
			@Override
		    protected void paintFocus(Graphics g, AbstractButton b,
                    Rectangle viewRect, Rectangle textRect, Rectangle iconRect) {
		    }
		});
		this.setBorder(new EmptyBorder(5, 10, 5, 10));
		this.setBorderPainted(false);
		this.setContentAreaFilled(false);
		this.setPreferredSize(new Dimension(120, 30));
		this.setForeground(new Color(220, 220, 220));
		this.setFont(new Font("Open Sans", Font.PLAIN, 14));
	}

	@Override
	protected void paintComponent(Graphics g) {
		if (getModel().isPressed()) {
			g.setColor(new Color(60, 60, 60));
		} else if (getModel().isRollover()) {
			g.setColor(new Color(140, 140, 140));
		} else {
			g.setColor(new Color(100, 100, 100));
		}
		g.fillRect(0, 0, getWidth(), getHeight());
		super.paintComponent(g);
	}
}
