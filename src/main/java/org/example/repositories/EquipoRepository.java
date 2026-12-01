package org.example.repositories;

import org.example.models.Equipo;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.List;
import java.util.Optional;

public class EquipoRepository implements Repository<Equipo,Long>{

    private SessionFactory sessionFactory;

    public EquipoRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public Optional<Equipo> findById(Long id) {
        return Optional.ofNullable(
                sessionFactory.getCurrentSession()
                        .find(Equipo.class, id)
        );
    }

    @Override
    public List<Equipo> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("from Equipo", Equipo.class)
                .list();
    }

    @Override
    public Equipo save(Equipo entity) {
        var session = sessionFactory.getCurrentSession();
        if (entity.getId() != null && session.find(Equipo.class, entity.getId()) != null) {
            return session.merge(entity);
        }
        session.persist(entity);
        return entity;
    }

    @Override
    public void delete(Equipo entity) {

    }

    public Long count(String cat){
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("select count(e) from Equipo e where lower(e.categoria)=lower(:categoria)", Long.class)
                .setParameter("categoria", cat)
                .getSingleResult();
    }

    public List<Equipo> findDisponibleByCategoria(String cat){
        return sessionFactory.getCurrentSession()
                .createQuery(
                        "from Equipo e where lower(e.categoria) = lower(:categoria) " +
                        "and e.disponible = true order by e.nombre asc",
                        Equipo.class)
                .setParameter("categoria", cat)
                .list();
    }

    public List<Equipo> findByNombreContains(String text){
        return sessionFactory.getCurrentSession()
                .createQuery(
                        "from Equipo e where lower(e.nombre) like lower(:text) " +
                        "order by e.nombre asc",
                        Equipo.class)
                .setParameter("text", "%" + text + "%")
                .list();
    }
}
