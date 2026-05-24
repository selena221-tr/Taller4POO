package coleccionestaller;
import java.util.Comparator;
import java.util.*;

public class Catalogo {
    Scanner sc= new Scanner(System.in);

    public void buscar(Set<Pelicula> a, List<Pelicula> b, Map<String, List<Pelicula>> c){
        System.out.println("Desea buscar la pelicula por \n genero (coloque 1) \n nombre(2): ");
        switch (sc.nextInt()){
            case 1:
                System.out.println("Ingrese el genero: ");
                String genero = sc.next();

                if (c.containsKey(genero)) {
                    System.out.println(c.get(genero));
                } else {
                    System.out.println("Genero no encontrado");
                }
                break;

            case 2:
                System.out.println("Ingrese el nombre de la pelicula: ");
                String nombre = sc.nextLine();

                for (Pelicula p : a) {
                    if (p.getNombre().equals(nombre)) {
                        System.out.println(p);
                    }
                }
                break;
        }

    }


    public void ordenar(List<Pelicula> l){
        l.sort(
                Comparator.comparingDouble(Pelicula::getDuracion)
        );
        for (Pelicula p : l){
            System.out.println(p);
        }
    }
}
