//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

                int libros = 2;
                int peliculas = 3;
                int videojuegos =4;
                int musica = 5;
                int total = libros + peliculas + videojuegos + musica;


                double porcentajeLibros = (libros * 100.0) / total;
                double porcentajePeliculas = (peliculas * 100.0) / total;
                double porcentajeVideojuegos = (videojuegos * 100.0) / total;
                double porcentajeMusica = (musica * 100.0) / total;


                System.out.println("Total artículos:" + total);
                System.out.println("Libros:" +  porcentajeLibros + "%");
                System.out.println("Películas:" + porcentajePeliculas + "%");
                System.out.println("Videojuegos:" + porcentajeVideojuegos + "%");
                System.out.println("Música:" + porcentajeMusica + "%");
                }

            }
