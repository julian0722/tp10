package tp10;

public class Main {

	public static void main(String[] args) {

        Agenda agenda = new Agenda();

        Contacto c1 = new Contacto("Julian", "223456789");
        c1.agregarCelular("2231111111");
        c1.agregarCelular("2232222222");

        Contacto c2 = new Contacto("Pedro", "223987654");
        c2.agregarCelular("2233333333");

        agenda.agregarContacto(c1);
        agenda.agregarContacto(c2);

        System.out.println("Busqueda de Julian:");
        System.out.println(agenda.buscarContacto("Julian"));

        System.out.println("\nTodos los contactos:");
        agenda.mostrarContactos();
    }

	}


