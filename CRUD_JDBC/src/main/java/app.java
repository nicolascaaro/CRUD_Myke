package main;

import service.PersonaService;
import model.Persona;

import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        PersonaService service = new PersonaService();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("CRUD de Personas");
            System.out.println("1. Mostrar personas");
            System.out.println("2. Agregar persona");
            System.out.println("3. Editar persona");
            System.out.println("4. Eliminar persona");
            System.out.println("0. Salir");
            System.out.print("Escoja una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> {
                    List<Persona> personas = service.obtenerPersonas();
                    personas.forEach(System.out::println);
                }
                case 2 -> {
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Edad: ");
                    int edad = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    service.agregarPersona(nombre, edad, email);
                }
                case 3 -> {
                    System.out.print("id a editar: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nuevo nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Nueva edad: ");
                    int edad = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nuevo email: ");
                    String email = sc.nextLine();
                    service.editarPersona(id, nombre, edad, email);
                }
                case 4 -> {
                    System.out.print("id a eliminar: ");
                    int id = sc.nextInt();
                    service.borrarPersona(id);
                }
                case 0 -> System.out.println("Adios");
                default -> System.out.println("Opcion no válida");
            }
        } while (opcion != 0);
    }
}
