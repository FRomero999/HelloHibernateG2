package org.example;

import org.example.models.Compra;
import org.example.models.Equipo;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.time.LocalDate;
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

//        Equipo equipo = new Equipo();
//        equipo.setNombre("Pepote");
//        equipo.setCategoria("popo");
//        equipo.setDisponible(false);
//
//        sessionFactory.inTransaction( (session) -> {
//            Equipo e52 = session.find(Equipo.class, 52);
//            session.remove(e52);
//        });


        // Crear una compra de 3 unidades del equipo10

//        sessionFactory.inTransaction( (session) -> {
//            Equipo e10 = session.find(Equipo.class, 10);
//
//            Compra compra = new Compra();
//            compra.setEquipo(e10);
//            compra.setCantidad(3);
//            compra.setResponsable("Francisco");
//            compra.setFecha(LocalDate.now());
//
//            session.persist(compra);
//
//            System.out.println(compra);
//        });


//        sessionFactory.inSession( (session) -> {
//
//            var compra = session.find(Compra.class, 2);
//            System.out.println( compra.getEquipo().getNombre());
//        });

//        sessionFactory.inTransaction( (session) -> {
//
//            Equipo equipo = new Equipo();
//            equipo.setNombre("PepoteVI");
//            equipo.setCategoria("Game");
//            equipo.setDisponible(true);
//
//            Compra compra = new Compra();
//            compra.setFecha(LocalDate.now());
//            compra.setResponsable("Francisco");
//            compra.setCantidad(9999);
//            compra.setEquipo(equipo);
//
//            session.persist(compra);
//        });

//        // listado de compras de un usuario
//        sessionFactory.inSession( (session) -> {
//            Query<Compra> q = session.createQuery(
//                    "From Compra where responsable = :respon",
//                    Compra.class );
//            q.setParameter("respon","Oscar");
//            q.list().forEach(System.out::println);
//        });

//        sessionFactory.inSession( (session) -> {
//            Equipo e103 = session.find(Equipo.class, 103);
//            e103.getCompras().forEach(System.out::println);
//        });


        /*
            Reemplazar el equipo 103 por el 10 en todas las compras
         */


        sessionFactory.inTransaction( (session) -> {
            Equipo e103 = session.find(Equipo.class, 10);
            Equipo e10 = session.find(Equipo.class, 103);
            for (Compra compra : e103.getCompras()) {
                e103.removeCompra(compra);
                e10.addCompra(compra);
            }

        });

    }
}
