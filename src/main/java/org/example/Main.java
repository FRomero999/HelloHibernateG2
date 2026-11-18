package org.example;

import org.example.models.Equipo;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.logging.Logger;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static final Logger LOG = Logger.getLogger(Main.class.getName());
    static void main() {

        /*
            - Configurar POM
            - Añadir anotaciones a los modelos
            - Configurar Hibernate

         */

        var cfg = new Configuration().configure();
        SessionFactory sessionFactory = cfg.buildSessionFactory();

       /* try(Session session = sessionFactory.openSession()) {
            session.createQuery("from Equipo", Equipo.class)
                    .list()
                    .forEach(System.out::println);
        }

        sessionFactory.inSession(session -> {
            session.createQuery("from Equipo", Equipo.class)
                    .list()
                    .forEach(System.out::println);
        });
*/

        /*
        try {

            sessionFactory.inTransaction(session -> {
                LOG.info("Creando un equipo");
                session.flush();
                Equipo e10 = session.find(Equipo.class, 10);
                Equipo e11 = session.find(Equipo.class, 11);
                e10.setNombre(e10.getNombre().toLowerCase());
                e11.setNombre(e11.getNombre().toLowerCase());
                if(e10.getNombre().contains("asus")){
                    throw new RuntimeException("No se puede asus");
                }
            });
        }catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

*/

        Equipo equipo = new Equipo();
        equipo.setNombre("Pepote");
        equipo.setCategoria("popo");
        equipo.setDisponible(false);

        sessionFactory.inTransaction( (session) -> {
            Equipo e52 = session.find(Equipo.class, 52);
            session.remove(e52);
        });

    }
}
