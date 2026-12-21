// Azor Gaius
package calculatrice;

public class Calcul {

	public static double calculer (double nombre1, double nombre2, String operateur) {
		switch (operateur) {
		// Addition.
		case "+":
			return nombre1 + nombre2;
			
		// Soustraction.
		case "-":
			return nombre1 - nombre2;
		// Multiplication.
		case "x":
			return nombre1 * nombre2;
			
		// Division.
		case "÷":
			  if (nombre2 == 0) {
		            throw new ArithmeticException("Division par zero impossible");
		      }
			  return nombre1 / nombre2;
			  
		default:
			 return nombre2;
		}
	}
   
    }  