import dao.PeliculaDAO;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import modelo.Pelicula;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("midb.odb");
        PeliculaDAO dao = new PeliculaDAO(emf);
        System.out.println(dao.obtenerPeliculas());
        emf.close();
    }
}