import java.awt.Color;
import java.awt.Point;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BlockCreationAndDraggingFrame extends JFrame {
	public BlockCreationAndDraggingFrame() {
		super("블록 생성 및 드래깅 배치");
		setSize(400, 400);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		MyPanel contentPane = new MyPanel();
		setContentPane(contentPane);
		setVisible(true);
		
		contentPane.setFocusable(true);
		contentPane.requestFocus();
	}
	class MyPanel extends JPanel {
		private MyMouse ml = new MyMouse();
		
		public MyPanel() {
			setLayout(null);
			JButton Btn = new JButton("정렬");
			Btn.setBounds(10, 10, 70, 30); 
			this.add(Btn);
			Btn.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					Component[] comps = MyPanel.this.getComponents();
					int x = 10;
					int y = 50; 
					for (int i = 0; i < comps.length; i++) {
						if (comps[i] instanceof JLabel) {
							if (y + 80 > MyPanel.this.getHeight()) {
								System.exit(0);
							}
							comps[i].setLocation(x, y);
							x += 90;
							
							if (x + 80 > MyPanel.this.getWidth()) {
								x = 10;
								y += 90;
							}
						}
					}
					MyPanel.this.repaint();
					MyPanel.this.requestFocus();
				}
			});
			this.addKeyListener(new KeyAdapter() {
				public void keyPressed(KeyEvent e) {
					if(e.getKeyChar() == 'm') {
						JLabel la = new JLabel();
						la.setSize(80, 80);
						la.setLocation(100, 100);
						la.setOpaque(true);
						int r = (int)(Math.random()*256);
						int g = (int)(Math.random()*256);
						int b = (int)(Math.random()*256);
						la.setBackground(new Color(r,g,b));
						la.addMouseListener(ml);
						la.addMouseMotionListener(ml);
						MyPanel.this.add(la);
						MyPanel.this.repaint();
					}
				}
			});
		}
		class MyMouse extends MouseAdapter {
			private Point pressedP = null;
			public void mousePressed(MouseEvent e) {
				pressedP = e.getPoint(); 
			}
			public void mouseDragged(MouseEvent e) {
				Point draggedP = e.getPoint();
				int distX = draggedP.x - pressedP.x; 
				int distY = draggedP.y - pressedP.y; 
				JLabel la = (JLabel)e.getSource(); 
				la.setLocation(la.getX() + distX, la.getY() + distY); 
			}
		}
	}
	public static void main(String[] args) {
		new BlockCreationAndDraggingFrame();
	}
}
