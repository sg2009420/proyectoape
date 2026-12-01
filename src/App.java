import java.nio.charset.MalformedInputException;

public class App {
    public static void main(String[] args) throws Exception {
        
// auto unauto = new auto("fiat", "strada", "negro",1899);


// System.out.println("modelo: " + unauto.getmodelo());
// System.out.println("año: " + unauto.getaño());

// unauto.setaño(1993);

// System.out.println("año: " + unauto.getaño());

Scanner sc = new Scanner(System.in);
        Inventario miInventario = new Inventario();

        for (int i = 0; i < 3; i++) {
            System.out.print("Ingrese ID: ");
            int id = sc.nextInt();
            sc.nextLine(); // Limpia el salto de línea

            System.out.print("Ingrese nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Ingrese telefono: ");
            String telefono = sc.nextInt();

System.out.print("Ingrese Mail: ");
            String Mail = sc.nextInt();


            Articulo Contacto = new Contacto (id, nombre,telefono,mail);
            miMail.agregarContacto(nuevo);
        }


        System.out.println("--- LISTA DE CONTACTOS ---");
for (Contacto art : miInventario.getContactos()) {
    System.out.println(art.getId() + " - " + art.getNombre() + art.getMail() + " - " + art.getTelefono());
}

    }

}
