package mastermind;

import java.util.*;

public class Mastermind {
    private static final int TAMANO_POR_DEFECTO = 4;
    private final Random alea = new Random();
    private String combinacionSecreta;

    // Constructores
    public Mastermind(int tam) {
        if (tam > 10 || tam <= 0) {
            throw new MastermindException("Argumento debe ser positivo y menor que 10");
        }
        generaCombinacionSecreta(tam);
    }

    public Mastermind() {
        this(TAMANO_POR_DEFECTO);
    }

    // No se puede repetir digito en la cadena
    private void generaCombinacionSecreta(int tam) {
        StringBuilder secreta = new StringBuilder(tam);
        while (secreta.length() < tam) {
            int n = alea.nextInt(10);
            if (secreta.indexOf(String.valueOf(n)) < 0) {
                secreta.append(n); // si no esta el digito en la cadena, se agrega.
            }
            combinacionSecreta = secreta.toString();
        }

    }

    // Metodo que proporcione la longitud de combinación en este juego.
    public int getLongitud() {
        return this.combinacionSecreta.length();
    }

    private boolean validaCombinacion(String cifras) {
        /*
        // Opcion 1
        int longitud = getLongitud();
        if (
                (cifras.matches("\\d+{" + longitud + "}")) // verifica que sean todos digitos y mismo tamaño de longitud
                && (cifras.chars().distinct().count() == longitud)
        ) {
            return true;
        } else {
            return false;
        }
        */

        // Opcion 2
        int longitud = getLongitud();
        if (!cifras.matches("\\d+{" + longitud + "}")) {
            return false;
        }
        Set<Character> unicos = new HashSet<>(); // defino conjunto unico de caracteres
        for (char c : cifras.toCharArray()) {
            if (!unicos.add(c)) {
                return false;
            }
        }
        return true;
    }

    public Movimiento intento(String cifras) {
        if (!validaCombinacion(cifras)) {
            throw new MastermindException("La cadena no es valida");
        }
        int colocadas = 0;
        int descolocadas = 0;
        for (int i = 0; i < cifras.length(); i++) {
            if (cifras.charAt(i) == combinacionSecreta.charAt(i)) {
                colocadas++; // existe el digito en posicion correcta
            } else if (cifras.indexOf(combinacionSecreta.charAt(i)) > -1) {
                descolocadas++; // existe el digito pero en otra posición
            }
        }
        return new Movimiento(cifras, colocadas, descolocadas);
    }

    public String getSecreto() {
        return combinacionSecreta;
    }

}
