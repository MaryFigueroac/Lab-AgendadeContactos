import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class Agenda {

    private Map<String, Contacto> contactos;
    private Set<String> grupos;
    private Map<String, List<Contacto>> contactosPorGrupo;

    public Agenda() {
        contactos = new HashMap<>();
        grupos = new HashSet<>();
        contactosPorGrupo = new HashMap<>();
    }

    public void agregarContacto(Contacto contacto) {

        if (contactos.containsKey(contacto.getNombre())) {

            System.out.println("Ya existe un contacto con ese nombre.");

        } else {

            contactos.put(contacto.getNombre(), contacto);

            System.out.println("Contacto agregado correctamente.");
        }

    }

    public Contacto buscarContacto(String nombre) {

        return contactos.get(nombre);

    }

    public void eliminarContacto(String nombre) {

        Contacto contacto = contactos.remove(nombre);

        if (contacto != null) {

            for (List<Contacto> lista : contactosPorGrupo.values()) {
                lista.remove(contacto);
            }

            System.out.println("Contacto eliminado.");

        } else {

            System.out.println("Contacto no encontrado.");

        }

    }

    public void listaContactos() {

        if (contactos.isEmpty()) {

            System.out.println("No hay contactos registrados.");
            return;

        }

        TreeMap<String, Contacto> ordenados = new TreeMap<>(contactos);

        for (Contacto contacto : ordenados.values()) {

            System.out.println(contacto);

        }

    }

    public void agregarGrupo(String nombreGrupo) {

        if (grupos.add(nombreGrupo)) {

            contactosPorGrupo.put(nombreGrupo, new ArrayList<>());

            System.out.println("Grupo agregado.");

        } else {

            System.out.println("Ese grupo ya existe.");

        }

    }

    public void agregarContactoAGrupo(String nombreContacto, String nombreGrupo) {

        Contacto contacto = contactos.get(nombreContacto);

        if (contacto == null) {

            System.out.println("El contacto no existe.");
            return;

        }

        if (!grupos.contains(nombreGrupo)) {

            System.out.println("El grupo no existe.");
            return;

        }

        List<Contacto> lista = contactosPorGrupo.get(nombreGrupo);

        if (!lista.contains(contacto)) {

            lista.add(contacto);
            System.out.println("Contacto agregado al grupo.");

        } else {

            System.out.println("Ese contacto ya pertenece al grupo.");

        }

    }

    public void listaGrupos() {

        if (grupos.isEmpty()) {

            System.out.println("No hay grupos.");

        } else {

            for (String grupo : grupos) {

                System.out.println(grupo);

            }

        }

    }

    public void mostrarContactosPorGrupo(String nombreGrupo) {

        if (!grupos.contains(nombreGrupo)) {

            System.out.println("El grupo no existe.");
            return;

        }

        List<Contacto> lista = contactosPorGrupo.get(nombreGrupo);

        if (lista.isEmpty()) {

            System.out.println("No hay contactos en este grupo.");

        } else {

            for (Contacto contacto : lista) {

                System.out.println(contacto);

            }

        }

    }

}