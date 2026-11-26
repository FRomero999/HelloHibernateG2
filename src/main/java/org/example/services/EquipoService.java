package org.example.services;

import org.example.models.Equipo;
import org.example.repositories.EquipoRepository;
import org.hibernate.SessionFactory;

public class EquipoService {

    private final SessionFactory sessionFactory;
    private final EquipoRepository repoEquipo;

    public EquipoService(SessionFactory sf, EquipoRepository repo) {
        this.sessionFactory = sf;
        this.repoEquipo = repo;
    }

    public void addNewEquipo(String name, String category) {

        if (name == null || category == null) {
            throw new NullPointerException("name and category cannot be null");
        }

        name = name.trim();
        category = category.trim();

        if (name.isEmpty() || category.isEmpty()) {
            throw new IllegalArgumentException("name and category cannot be empty");
        }

        Equipo equipo = new Equipo();
        equipo.setNombre(name);
        equipo.setCategoria(category);
        equipo.setDisponible(true);

        sessionFactory.getCurrentSession().beginTransaction();
        repoEquipo.save(equipo);
        sessionFactory.getCurrentSession().getTransaction().commit();

    }

}
