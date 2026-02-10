import java.util.Scanner;

public class ConversorMenu {
    private Scanner scanner = new Scanner(System.in);
    private ConversorServicio servicio = new ConversorServicio();

    public void iniciar() {
        int opcion = 0;

        while (opcion != 7) {
            System.out.println("===== CONVERSOR DE MONEDAS =====");
            System.out.println("1. USD -> COP");
            System.out.println("2. COP -> USD");
            System.out.println("3. USD -> BRL");
            System.out.println("4. BRL -> USD");
            System.out.println("5. USD -> ARS");
            System.out.println("6. ARS -> USD");
            System.out.println("7. Salir");
            System.out.print("Elige una opción: ");

            opcion = scanner.nextInt();

            if (opcion == 7) {
                System.out.println("Programa finalizado.");
                break;
            }

            System.out.print("Ingresa el valor a convertir: ");
            double valor = scanner.nextDouble();

            double resultado = servicio.convertir(opcion, valor);

            if (resultado != -1) {
                System.out.println("Resultado: " + resultado);
            } else {
                System.out.println("Opción inválida.");
            }

            System.out.println();
        }
    }
}
