import java.util.Scanner;

public class MenuAreas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("----- MENÚ DE OPCIONES -----");
        System.out.println("1 - Calcular área de un triángulo");
        System.out.println("2 - Calcular área de un círculo");
        System.out.println("3 - Calcular área de un cono");
        System.out.println("4 - Calcular área de un cilindro");
        System.out.println("5 - Calcular volumen de una esfera");
        System.out.println("6 - Salir del programa");
        System.out.print("Seleccione una opción: ");

        int opcion = sc.nextInt();

        switch (opcion) {

            case 1:
                System.out.println("Calcular área de un triángulo");
                System.out.print("Introduce la base: ");
                double base = sc.nextDouble();

                System.out.print("Introduce la altura: ");
                double altura = sc.nextDouble();

                double areaTri = (base * altura) / 2;
                System.out.println("El área del triángulo es: " + areaTri);
                break;

            case 2:
                System.out.println("Calcular área de un círculo");
                System.out.print("Introduce el radio: ");
                double radio = sc.nextDouble();

                double areaCir = Math.PI * radio * radio;
                System.out.println("El área del círculo es: " + areaCir);
                break;

            case 3:
                System.out.println("Calcular área de un cono");
                System.out.print("Introduce el radio: ");
                double r = sc.nextDouble();

                System.out.print("Introduce la generatriz: ");
                double g = sc.nextDouble();

                double areaCono = Math.PI * r * (r + g);
                System.out.println("El área del cono es: " + areaCono);
                break;

            case 4:
                System.out.println("Calcular área de un cilindro");
                System.out.print("Introduce el radio: ");
                double rc = sc.nextDouble();

                System.out.print("Introduce la altura: ");
                double h = sc.nextDouble();

                double areaCil = 2 * Math.PI * rc * (rc + h);
                System.out.println("El área del cilindro es: " + areaCil);
                break;

            case 5:
                System.out.println("Calcular volumen de una esfera");
                System.out.print("Introduce el radio: ");
                double re = sc.nextDouble();

                double volumenEsfera = (4.0 / 3.0) * Math.PI * Math.pow(re, 3);
                System.out.println("El volumen de la esfera es: " + volumenEsfera);
                break;

            case 6:
                System.out.println("Saliendo del programa...");
                break;

            default:
                System.out.println("Opción no válida");
        }

        sc.close();
    }
}
