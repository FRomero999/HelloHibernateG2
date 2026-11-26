package org.example;

import org.example.models.Equipo;
import org.example.repositories.EquipoRepository;
import org.example.services.EquipoService;
import org.hibernate.Session;

public class Main2 {

    static void main() {

        EquipoRepository repo = new EquipoRepository(
                SessionFactoryProvider.getSessionFactory()
        );

        EquipoService service = new EquipoService(
                SessionFactoryProvider.getSessionFactory(),
                repo
        );

        service.addNewEquipo("Pepote X","pip");

//        SessionFactoryProvider.getSessionFactory().getCurrentSession().beginTransaction();
//        repo.findAll().forEach(System.out::println);
//        repo.findById(10L).ifPresent((equipo) -> {
//            equipo.setNombre(equipo.getNombre().toUpperCase());
//            equipo.setCategoria(equipo.getCategoria().toUpperCase());
//        });
//        SessionFactoryProvider.getSessionFactory().getCurrentSession().getTransaction().commit();

    }
}
