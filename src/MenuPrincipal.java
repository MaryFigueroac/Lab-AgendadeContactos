import java.util.Scanner;

public class MenuPrincipal {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Agenda agenda = new Agenda();

        int opcion = 0;

        while (opcion != 9) {

            System.out.println("\n====== AGENDA DE CONTACTOS ======");
            System.out.println("1. Agregar contacto");
            System.out.println("2. Buscar contacto");
            System.out.println("3. Eliminar contacto");
            System.out.println("4. Lista contactos");
            System.out.println("5. Crear grupo");
            System.out.println("6. Agregar contacto a grupo");
            System.out.println("7. Lista grupos");
            System.out.println("8. Mostrar contactos por grupo");
            System.out.println("9. Salir");
            System.out.print("Seleccione una opción: ");

            if (!scanner.hasNextInt()) {

                System.out.println("Debe ingresar un número.");

                scanner.nextLine();

                continue;

            }

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1 -> {

                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();

                    System.out.print("Teléfono: ");
                    String telefono = scanner.nextLine();

                    System.out.print("Email: ");
                    String email = scanner.nextLine();

                    Contacto contacto = new Contacto(nombre, telefono, email);

                    agenda.agregarContacto(contacto);

                }

                case 2 -> {

                    System.out.print("Nombre del contacto: ");
                    String nombre = scanner.nextLine();

                    Contacto contacto = agenda.buscarContacto(nombre);

                    if (contacto != null) {

                        System.out.println(contacto);

                    } else {

                        System.out.println("Contacto no encontrado.");

                    }

                }

                case 3 -> {

                    System.out.print("Nombre del contacto: ");
                    String nombre = scanner.nextLine();

                    agenda.eliminarContacto(nombre);

                }

                case 4 -> agenda.listaContactos();

                case 5 -> {

                    System.out.print("Nombre del grupo: ");
                    String grupo = scanner.nextLine();

                    agenda.agregarGrupo(grupo);

                }

                case 6 -> {

                    System.out.print("Nombre del contacto: ");
                    String nombre = scanner.nextLine();

                    System.out.print("Nombre del grupo: ");
                    String grupo = scanner.nextLine();

                    agenda.agregarContactoAGrupo(nombre, grupo);

                }

                case 7 -> agenda.listaGrupos();

                case 8 -> {

                    System.out.print("Nombre del grupo: ");
                    String grupo = scanner.nextLine();

                    agenda.mostrarContactosPorGrupo(grupo);

                }

                case 9 -> System.out.println("Gracias por usar la agenda.");

                default -> System.out.println("Opción inválida.");

            }

        }

        scanner.close();

    }

}