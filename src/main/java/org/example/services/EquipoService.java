package org.example.services;

import org.example.models.Equipo;
import org.example.repositories.EquipoRepository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.List;

import java.util.List;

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


    public Long totalEquipo(String category) {
        if (category == null) {
            throw new NullPointerException("category cannot be null");
        }
        if (category.isEmpty()) {
            throw new IllegalArgumentException("category cannot be empty");
        }

        Long salida;
        sessionFactory.getCurrentSession().beginTransaction();
        salida = repoEquipo.count(category);
        sessionFactory.getCurrentSession().getTransaction().commit();
        return salida;
    }

    public List<Equipo> HU1listEquipoAvailablesByCategory(String category) {
        if (category == null) {
            throw new NullPointerException("category cannot be null");
        }
        if (category.isBlank()) {
            throw new IllegalArgumentException("category cannot be empty");
        }

        List<Equipo> salida;
        sessionFactory.getCurrentSession().beginTransaction();
        salida = repoEquipo.findDisponibleByCategoria(category.trim());
        sessionFactory.getCurrentSession().getTransaction().commit();
        return salida;
    }

    public List<Equipo> HU2listEquipoContainsText(String text) {
        if (text == null) {
            throw new NullPointerException("text cannot be null");
        }
        List<Equipo> salida;
        sessionFactory.getCurrentSession().beginTransaction();
        if(text.isBlank() || text.trim().length() < 4) {
            salida = repoEquipo.findAll();
        } else {
            salida = repoEquipo.findByNombreContains(text.trim());
        }
        sessionFactory.getCurrentSession().getTransaction().commit();
        return salida;
    }

}
