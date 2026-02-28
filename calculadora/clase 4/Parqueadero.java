import java.util.Scanner;

public class Parqueadero {

    static boolean[] cupos = new boolean[10]; // 10 cupos: false = libre, true = ocupado

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== SISTEMA DE PARQUEADERO ===");
            System.out.println("1. Ver todos los cupos");
            System.out.println("2. Reservar cupo");
            System.out.println("3. Mostrar solo disponibles");
            System.out.println("4. Ver contador");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    mostrarCupos();
                    break;
                case 2:
                    reservarCupo(sc);
                    break;
                case 3:
                    mostrarDisponibles();
                    break;
                case 4:
                    mostrarContador();
                    break;
                case 5:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 5);

        sc.close();
    }

    public static void mostrarCupos() {
        System.out.println("\nEstado de los cupos:");
        for (int i = 0; i < cupos.length; i++) {
            System.out.println("Cupo " + i + ": " + (cupos[i] ? "Ocupado" : "Libre"));
        }
    }

    public static void reservarCupo(Scanner sc) {
        System.out.print("Ingrese número de cupo (0-9): ");
        int numero = sc.nextInt();

        if (numero < 0 || numero >= cupos.length) {
            System.out.println("Número inválido.");
            return;
        }

        if (!cupos[numero]) {
            cupos[numero] = true;
            System.out.println("✅ Cupo reservado exitosamente");
        } else {
            System.out.println("⚠️ Este cupo ya está ocupado");
        }
    }

    public static void mostrarDisponibles() {
        System.out.println("\nCupos disponibles:");
        for (int i = 0; i < cupos.length; i++) {
            if (!cupos[i]) {
                System.out.println("Cupo " + i);
            }
        }
    }

    public static void mostrarContador() {
        int libres = 0;
        int ocupados = 0;

        for (boolean cupo : cupos) {
            if (cupo) {
                ocupados++;
            } else {
                libres++;
            }
        }

        System.out.println("\n📊 Cupos libres: " + libres);
        System.out.println("📊 Cupos ocupados: " + ocupados);
    }
}