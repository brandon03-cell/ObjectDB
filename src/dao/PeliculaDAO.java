package dao;

import jakarta.persistence.Embeddable;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;
import modelo.Pelicula;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PeliculaDAO {
    private EntityManagerFactory emf;

    public PeliculaDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public void insetarPelicula(Pelicula p) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(p);
        em.getTransaction().commit();
        em.close();
    }

    public void actualizarPelicula(int id, Pelicula actualizada) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Pelicula p = em.find(Pelicula.class, id);
        if (p != null) {
            p.setTitulo(actualizada.getTitulo());
            p.setDuracion(actualizada.getDuracion());
            p.setGenero(actualizada.getGenero());
        }
        em.getTransaction().commit();
        em.close();
    }

    public Pelicula obtenerPelicula(int id) {
        EntityManager em = emf.createEntityManager();
        Pelicula p = em.find(Pelicula.class, id);
        em.close();
        return p;
    }

    public void borrarPelicula(int id) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Pelicula p = em.find(Pelicula.class, id);
        if (p != null) {
            em.remove(p);
        }
        em.getTransaction().commit();
        em.close();
    }

    public List<Pelicula> obtenerPeliculas() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Pelicula> query = em.createQuery("select p from Pelicula p", Pelicula.class);
        List<Pelicula> peliculas = query.getResultList();
        em.close();
        return peliculas;
    }

    public double mediaDuracion() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Double> query = em.createQuery("select avg(p.duracion) from Pelicula p", Double.class);
        Double media = query.getSingleResult();
        em.close();
        return media;
    }

    public Map<String, Long> peliculas() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Object[]> query = em.createQuery("select p.genero, count(p) " +
                "from Pelicula p group by p.genero", Object[].class);
        List<Object[]> resultados = query.getResultList();
        Map<String, Long> mapa = new HashMap<>();
        for (Object[] fila : resultados) {
            String genero = (String) fila[0];
            long cuenta = (long) fila[1];
            mapa.put(genero, cuenta);
        }
        em.close();
        return mapa;
    }

    public List<Pelicula> obtenerPeliculasDeGenero(String genero) {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Pelicula> query = em.createQuery("select p from Pelicula p where " +
                "p.genero = :genero", Pelicula.class);
        query.setParameter("genero", genero);
        List<Pelicula> peliculas = query.getResultList();
        em.close();
        return peliculas;
    }

}
