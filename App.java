import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class App {

    static Scanner teclado = new Scanner(System.in);

    static ArrayList<Integer> listaIds = new ArrayList<>();
    static ArrayList<String> listaNombres = new ArrayList<>();
    static ArrayList<Integer> listaEdades = new ArrayList<>();

    public static void main(String[] args) throws Exception {
        mostrarMenu();

    }

    public static void mostrarMenu() {

        int opcion;
        boolean salir = false;

        while (!salir) {
            System.out.print("===== SISTEMA DE GESTIÓN DE ESTUDIANTES =====\r\n" + //
                    "\r\n" + //
                    "1. Agregar estudiante\r\n" + //
                    "2. Mostrar estudiantes\r\n" + //
                    "3. Buscar estudiante por ID\r\n" + //
                    "4. Salir\r\n" + //
                    "\r\n" + //
                    "Seleccione una opción: ");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    agregarEstudiante();
                    break;
                case 2:
                    mostrarEstudiantes();
                    break;
                case 3:
                    buscarEstudiantes();
                    break;
                case 4:
                    System.out.println("Saliendo...");
                    salir = true;
                    break;

                default:
                    break;
            }
        }

    }

    public static void agregarEstudiante() {
        int id;
        String nombre;
        int edad;

        try{
            System.out.print("Ingresa ID: ");
            id = teclado.nextInt();
            teclado.nextLine();
        
        } catch (InputMismatchException e) {
            System.out.println("Debes ingresar números enteros. ");

            teclado.nextLine();

            return;
        }
        System.out.print("Ingresa nombre: ");
        nombre = teclado.nextLine();

        try{
            System.out.print("Ingresa edad: ");
            edad = teclado.nextInt();
        
        } catch (InputMismatchException e){
        
            System.out.println("Debes ingresar números enteros. ");

            teclado.nextLine();

            return;
        }
        listaIds.add(id);
        listaNombres.add(nombre);
        listaEdades.add(edad);

        System.out.println("\nEstudiante agregado correctamente.\n");

    }

    public static void mostrarEstudiantes() {

        if (listaIds.size() == 0) {
            System.out.println("\nNo hay estudiantes registrados.\n");
            return;
        }
        System.out.println("\n\n----------------------------------");
        System.out.println("Lista de estudiantes:\n");

        for (int i = 0; i < listaIds.size(); i++) {

            System.out.println("Estudiante #" + (i + 1));
            System.out.println("ID: " + listaIds.get(i));
            System.out.println("Nombre: " + listaNombres.get(i));
            System.out.println("Edad: " + listaEdades.get(i) + "\n");
        }

        System.out.println("----------------------------------\n");

    }

    public static void buscarEstudiantes() {

        int id_buscar = 0;

        System.out.print("Ingresa ID a buscar: ");

        try {

            id_buscar = teclado.nextInt();

        } catch (InputMismatchException e) {

            System.out.println("Debes ingresar números.");

            teclado.nextLine();

            return;
        }

        boolean encontrado = false;

        for (int i = 0; i < listaIds.size(); i++) {

            if (listaIds.get(i) == id_buscar) {

                encontrado = true;

                System.out.println("\n----------------------------------");
                System.out.println("Estudiante encontrado:\n");

                System.out.println("ID: " + listaIds.get(i));
                System.out.println("Nombre: " + listaNombres.get(i));
                System.out.println("Edad: " + listaEdades.get(i));

                System.out.println("----------------------------------\n");
            }
        }

        if (!encontrado) {

            System.out.println("\n==== No se encontró estudiante ====\n");
        }
    }
}
