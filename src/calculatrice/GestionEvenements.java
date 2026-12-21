
package calculatrice;

import javax.swing.JTextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class GestionEvenements implements ActionListener {
	private JTextField ecran;
	private double premierNombre = 0;
	private String operateur = "";
	private boolean nouvelAffichage = false;
	
	public GestionEvenements (JTextField ecran) {
		this.ecran = ecran;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		String touche = e.getActionCommand();
		
		if(touche.equals("Effacer")) {
			reinitialiser();
		}else if (touche.equals("=")) {
			calculerResultat();
		}else if (estUnOperateur(touche)) {
			if (ecran.getText().equals("Erreur")) {
				reinitialiser();
			}
			premierNombre = Double.parseDouble(ecran.getText());
			operateur = touche;
			nouvelAffichage=true;
		}else {
			ajouterChiffre(touche);
		}
	}
	
	private void ajouterChiffre (String chiffre) {
		if (nouvelAffichage) {
			ecran.setText("");
			nouvelAffichage = false;
		}
		if (ecran.getText().equals("0")) {
			ecran.setText("");
		}
		ecran.setText(ecran.getText() + chiffre);
	}
	
	private void calculerResultat () {
		if (operateur.isEmpty()) {
			return;
		}
		double deuxiemeNombre = Double.parseDouble(ecran.getText());
		try {
			double resultat = Calcul.calculer(premierNombre, deuxiemeNombre, operateur);
			ecran.setText(formater(resultat));
		}catch (ArithmeticException e ) {
			ecran.setText("Erreur");
		}
		operateur = "";
		nouvelAffichage = true;
	}
	
	private void reinitialiser () {
		ecran.setText("0");
		premierNombre = 0;
		operateur = "";
		nouvelAffichage= false; 
	}
	
	private boolean estUnOperateur (String touche) {
		return touche.equals("+") || touche.equals("-") || touche.equals("x") || touche.equals("÷");
	}
	
	private String formater (double valeur) {
		if (valeur == (long)valeur) {
			return String.valueOf((long)valeur);
		}
		return String.valueOf(valeur);
	}

}
