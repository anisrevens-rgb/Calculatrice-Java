package calculatrice;

public class Calcul {

    // Addition.
    public double addition(double nombre1, double nombre2) {
        double resultat = nombre1 + nombre2;
        return resultat;
    }

    // Soustraction.
    public double soustraction(double nombre1, double nombre2) {
        double resultat = nombre1 - nombre2;
        return resultat;
    }

    // Multiplication.
    public double multiplication(double nombre1, double nombre2) {
        double resultat = nombre1 * nombre2;
        return resultat;
    }

    // Division.
    public double division(double nombre1, double nombre2) {
        if (nombre2 == 0) {
            throw new ArithmeticException("Division par zero impossible");
        }

        double resultat = nombre1 / nombre2;
        return resultat;
    }
}
