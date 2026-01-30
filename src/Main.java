import java.util.Scanner;

public class Main
{
    public static void main (String[] args)
    {
        Scanner sc = new Scanner(System.in);
        AdressBook adressBook = new AdressBook();

        adressBook.load();

        int option;

        do {
            System.out.println("1. Mostrar contactos");
            System.out.println("2. Crear nuevo contacto");
            System.out.println("3. Eliminar contacto");
            System.out.println("4. Salir");
            System.out.print("Seleccione Opción: ");

            option = sc.nextInt();

            sc.nextLine();

            switch (option)
            {
                case 1:
                    adressBook.list();
                    break;

                case 2:

                    System.out.println("Ingrese numero del contacto");
                     String number = sc.nextLine();
                     System.out.println("Ingrese nombre");
                     String name = sc.nextLine();
                     adressBook.contactCreate(number, name);
                    break;

                case 3:
                    System.out.println("Ingrese numero a eliminar");
                    String deleteNumber = sc.nextLine();
                    adressBook.contactDelete(deleteNumber);
                    break;

                case 4:
                    System.out.println("Salir");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while (option != 4);

        //adressBook.save();

    }
}