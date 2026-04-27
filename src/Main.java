import dao.PeliculaDAO;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import modelo.Pelicula;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("midb.odb");
        PeliculaDAO dao = new PeliculaDAO(emf);
        Pelicula p = new Pelicula("Cars2", 85, "Animación");
        System.out.println(dao.obtenerPelicula(1));
        emf.close();
    }
}