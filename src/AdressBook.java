import java.util.HashMap;
import java.io.*;


public class AdressBook
{

    private HashMap <String, String> contacts;
    //Atributo

        public AdressBook()
        {
            contacts = new HashMap<>();       // Constructor
        }
    public void load()
    {
        File fileContacts = new File("contacts.csv");

        if (!fileContacts.exists())
        {
            System.out.println("No existe el archivo contacts.csv");
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(fileContacts)))
        {
            String line;

            while ((line = br.readLine()) != null)
            {
                //System.out.println(line); //
                String[] parts= line.split(",", 2);
                String number = parts[0].trim();
                String name = parts[1].trim();
                contacts.put(number, name);
            }

        }
        catch (IOException e)
        {
            System.out.println("Error al leer el archivo");
        }
    }

    public void save()
    {
        File fileContacts = new File("contacts.csv");

        try (BufferedWriter bw= new BufferedWriter (new FileWriter(fileContacts)))
        {
            for (String number : contacts.keySet())
            {
            String name = contacts.get(number);
            bw.write(number + "," + name);
            bw.newLine();
        }

        }
    catch (IOException e)
    {
    System.out.println("Error al guardar " + e.getMessage());
        e.printStackTrace();
        System.out.println("GUARDANDO EN: " + fileContacts.getAbsolutePath());

    }
        System.out.println("GUARDANDO EN: " + fileContacts.getAbsolutePath());
        System.out.println("CONTACTOS EN MEMORIA: " + contacts.size());

    }

    public void list() {
        System.out.println("Contactos:");

        if (contacts.isEmpty()) {
            System.out.println("(Agenda vacía)");
            return;
        }

        for (String number : contacts.keySet())
        {
            System.out.println(number + " : " + contacts.get(number));
        }
    }


    public void contactCreate (String number,String name)
    {

        if (number == null || number.isEmpty() || name == null || name.isEmpty())
        {
            System.out.println("Ingrese valor valido");
            return;
        }

        contacts.put(number, name);
        System.out.println("Contacto Guardado");
        save();

    }


    public void contactDelete (String deleteNumber)
    {
        if (deleteNumber == null || deleteNumber.isEmpty())
        {
            System.out.println("Ingrese un número válido");
            return;
        }

        if (contacts.containsKey(deleteNumber)) {
            contacts.remove(deleteNumber);   // borra del HashMap
            save();                    // guarda al CSV
            System.out.println("Contacto eliminado");
        } else {
            System.out.println("Número no encontrado");
        }
    }




}




