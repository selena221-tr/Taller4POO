package coleccionestaller;
import java.util.*;


public class TestPelicula {

    public static void main(String[] args) {

        Scanner sc= new Scanner(System.in);

        List<Pelicula> peliculas =  new ArrayList<>();
        Map<String, List<Pelicula>> generos = new HashMap<>();


        System.out.println("Cuántas películas desea ingresar?: ");
        int numeroPeliculas=  sc.nextInt();

        for (int i =0; i<numeroPeliculas; i++){

            sc.nextLine();
            Pelicula p = new Pelicula();

            System.out.println("Nombre de la pelicula " + (i+1));
            String nombre = sc.nextLine();
            p.setNombre(nombre);

            System.out.println("Director de la pelicula");
            String director = sc.nextLine();
            p.setDirector(director);

            System.out.println("Genero de la pelicula");
            String genero = sc.next();
            p.setGenero(genero);

            System.out.println("Duracion de la pelicula");
            double duracion = sc.nextDouble();
            p.setDuracion(duracion);

            System.out.println("Año de estreno: ");
            int anio = sc.nextInt();
            p.setAnioEstreno(anio);

            System.out.println("Rating de la pelicula: ");
            double rating= sc.nextDouble();
            p.setRating(rating);

            peliculas.add(p);
         }

        Set<Pelicula> norepetidas = new HashSet<>(peliculas);

        for(Pelicula p: norepetidas){
            generos.putIfAbsent(p.getGenero(), new ArrayList<>());
            generos.get(p.getGenero()).add(p);
        }

        Catalogo c = new Catalogo();
        System.out.println("--- BUSQUEDA ---");
        c.buscar(norepetidas, peliculas,generos);

        System.out.println("---ORDENAR POR DURACION---");
        c.ordenar(peliculas);

        System.out.println("---ORDENAR POR NOMBRE---");
        Set<Pelicula> ordenadasPorNombre = new TreeSet<>( Comparator.comparing(Pelicula::getNombre));
        ordenadasPorNombre.addAll(peliculas);
        for(Pelicula p: ordenadasPorNombre){
            System.out.println(p);
        }
    }

}
