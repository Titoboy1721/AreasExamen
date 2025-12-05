import java.util.Scanner;

public class MenuAreas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("----- MENÚ DE OPCIONES -----");
        System.out.println("1 - Calcular área de un triángulo");
        System.out.println("2 - Calcular área de un círculo");
        System.out.println("3 - Calcular área de un cono");
        System.out.println("4 - Calcular área de un cilindro");
        System.out.print("Seleccione una opción: ");

        int opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                System.out.println("Calcular área de un triángulo");
                break;

            case 2:
                System.out.println("Calcular área de un círculo");
                break;

            case 3:
                System.out.println("Calcular área de un cono");
                break;

            case 4:
                System.out.println("Calcular área de un cilindro");
                break;

            default:
                System.out.println("Opción no válida");
        }

        sc.close();
    }
}
