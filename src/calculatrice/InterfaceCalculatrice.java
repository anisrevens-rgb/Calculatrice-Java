package calculatrice;

import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.awt.Color;

public class InterfaceCalculatrice extends JFrame {

	private JTextField ecran;

	public InterfaceCalculatrice() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setTitle("Ma Calculatrice");
		setSize(446, 410);
		setResizable(false);
		getContentPane().setLayout(null);

		ecran = new JTextField();
		ecran.setHorizontalAlignment(SwingConstants.RIGHT);
		ecran.setEditable(false);
		ecran.setFont(new Font("Tahoma", Font.BOLD, 24));
		ecran.setText("0");
		ecran.setBounds(10, 10, 410, 64);
		getContentPane().add(ecran);
		ecran.setColumns(10);
		GestionEvenements gestion = new GestionEvenements(ecran);

		JButton btn7 = new JButton("7");
		btn7.setBounds(10, 90, 95, 45);
		btn7.addActionListener(gestion);
		getContentPane().add(btn7);

		JButton btn8 = new JButton("8");
		btn8.setBounds(115, 90, 95, 45);
		btn8.addActionListener(gestion);
		getContentPane().add(btn8);

		JButton btn9 = new JButton("9");
		btn9.setBounds(220, 90, 95, 45);
		btn9.addActionListener(gestion);
		getContentPane().add(btn9);

		JButton btnDiviser = new JButton("÷");
		btnDiviser.setBounds(325, 90, 95, 45);
		btnDiviser.addActionListener(gestion);
		getContentPane().add(btnDiviser);

		JButton btn4 = new JButton("4");
		btn4.setBounds(10, 145, 95, 45);
		btn4.addActionListener(gestion);
		getContentPane().add(btn4);

		JButton btn5 = new JButton("5");
		btn5.setBounds(115, 145, 95, 45);
		btn5.addActionListener(gestion);
		getContentPane().add(btn5);

		JButton btn6 = new JButton("6");
		btn6.setBounds(220, 145, 95, 45);
		btn6.addActionListener(gestion);
		getContentPane().add(btn6);

		JButton btnMultiplier = new JButton("x");
		btnMultiplier.setBounds(325, 145, 95, 45);
		btnMultiplier.addActionListener(gestion);
		getContentPane().add(btnMultiplier);

		JButton btn1 = new JButton("1");
		btn1.setBounds(10, 200, 95, 45);
		btn1.addActionListener(gestion);
		getContentPane().add(btn1);

		JButton btn2 = new JButton("2");
		btn2.setBounds(115, 200, 95, 45);
		btn2.addActionListener(gestion);
		getContentPane().add(btn2);

		JButton btn3 = new JButton("3");
		btn3.setBounds(220, 200, 95, 45);
		btn3.addActionListener(gestion);
		getContentPane().add(btn3);

		JButton btnMoins = new JButton("-");
		btnMoins.setBounds(325, 200, 95, 45);
		btnMoins.addActionListener(gestion);
		getContentPane().add(btnMoins);

		JButton btn0 = new JButton("0");
		btn0.setBounds(10, 255, 200, 45);
		btn0.addActionListener(gestion);
		getContentPane().add(btn0);

		JButton btnEgal = new JButton("=");
		btnEgal.setBounds(220, 255, 95, 45);
		btnEgal.addActionListener(gestion);
		getContentPane().add(btnEgal);

		JButton btnPlus = new JButton("+");
		btnPlus.setBounds(325, 255, 95, 45);
		btnPlus.addActionListener(gestion);
		getContentPane().add(btnPlus);

		JButton btnEffacer = new JButton("Effacer");
		btnEffacer.setBackground(Color.RED);
		btnEffacer.setBounds(10, 310, 410, 45);
		btnEffacer.addActionListener(gestion);
		btnEffacer.setForeground(Color.white);
		getContentPane().add(btnEffacer);
		
	}
}