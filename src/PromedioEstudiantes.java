import java.util.Scanner;

public class PromedioEstudiantes {
    public static void main(String[] args) {
        Scanner nota= new Scanner(System.in);


for (int i=1; i<=3; i++ ) {
    System.out.println(i);

    System.out.println("Ingresa tu nota de Matematicas");
    int mate = nota.nextInt();
    System.out.println("Ingresa tu nota de Grografia");
    int geo = nota.nextInt();
    System.out.println("Ingresa  tu nota de Arte");
    int arte = nota.nextInt();

    double sumap = mate + geo + arte;

    double reslt = sumap / 3;

    System.out.println("Tu promedio es de= " + reslt);

    if (reslt >= 70) {
        System.out.println("Has Aprobado Felicidades ");
    } else {
        System.out.println("Has reprobado,  te esperamos en el siguiente curso");
    }
}



    }
}
