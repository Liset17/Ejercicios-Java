import java.util.InputMismatchException ;//Se importa la su clase
import java.util.Scanner;

public class ConversorTerminal {

    public static void main(String[] args) {

        Scanner variableScanner = new Scanner(System.in);
        System.out.println("Introduce un numero");  //String numString= variableScanner.nextLine();

        boolean numeroDecimal =false;

        int nume= 0;

        while (!numeroDecimal) {

            try {
               // numeroDecimal = variableScanner.nextLine();Aqui llamamos a el escaner para que automaticamente haga el cambio de string a entero
                 nume= Integer.parseInt(variableScanner.nextLine());
                numeroDecimal=true;
            }
            catch (NumberFormatException e) {//tambien se puede poner Exception que abarca toda las clases    (Se importa la su clase linea 1)
                System.out.println("Error de caracter, intoduce un numero");

            }
        }


        System.out.println("Numero Decimal "+ nume);

        String resultadoBinario = "Numero Binario de " + nume + "=" + Integer.toBinaryString(nume);

        String resultadoOctal = "Numero Octal de " + nume + "="+ Integer.toOctalString(nume);

        String resultadoHex = "Numero hexadecimal de " + nume + "= " + Integer.toHexString(nume);

    String mesaje =  resultadoBinario;

        mesaje +="\n" + resultadoOctal;

        mesaje += "\n" + resultadoHex;

        System.out.println("mesaje = " + mesaje);



}
    }






