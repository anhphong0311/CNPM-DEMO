package view.book;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import model.User;

public class SelectStatFrm extends JFrame implements ActionListener{
	private JButton btnBorrower, btnBook;
	private User user;

	public SelectStatFrm(User user) {
		super("Select stat");	
		this.user = user;

		JPanel listPane = new JPanel();
		listPane.setLayout(new BoxLayout(listPane, BoxLayout.PAGE_AXIS));

		JPanel lblPane = new JPanel();
		lblPane.setLayout(new BoxLayout(lblPane, BoxLayout.LINE_AXIS));
		lblPane.add(Box.createRigidArea(new Dimension(450, 0)));

		JLabel lblHome = new JLabel("SELECT STATISTICS TYPE");
		lblHome.setAlignmentX(Component.CENTER_ALIGNMENT);	
		lblHome.setFont (lblHome.getFont ().deriveFont (28.0f));
		listPane.add(lblHome);
		listPane.add(Box.createRigidArea(new Dimension(0,20)));

		btnBorrower = new JButton("Borrower Statistics");
		btnBorrower.setAlignmentX(Component.CENTER_ALIGNMENT);
		btnBorrower.addActionListener(this);
		listPane.add(btnBorrower);
		listPane.add(Box.createRigidArea(new Dimension(0,10)));

		btnBook = new JButton("Book Statistics");
		btnBook.setAlignmentX(Component.CENTER_ALIGNMENT);
		btnBook.addActionListener(this);
		listPane.add(btnBook);
		listPane.add(Box.createRigidArea(new Dimension(0,10)));

		this.setSize(600,300);				
		this.setLocation(200,10);
		this.add(listPane, BorderLayout.CENTER);
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		if((e.getSource() instanceof JButton)&&(((JButton)e.getSource()).equals(btnBook))) {
			(new BookStatFrm(user)).setVisible(true);
			this.dispose();
		}
	}
}
