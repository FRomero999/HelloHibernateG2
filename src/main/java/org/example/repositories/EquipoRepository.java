package org.example.repositories;

import org.example.models.Equipo;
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
}
