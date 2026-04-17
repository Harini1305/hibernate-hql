package hibernate.crud.example.util;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import hibernate.crud.example.entity.Movie;
import hibernate.crud.example.entity.Member;
public class HibernateUtil {

    private static SessionFactory factory;

    static {
        factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Movie.class)
                .addAnnotatedClass(Member.class)
                .buildSessionFactory();
    }

    public static SessionFactory getFactory() {
        return factory;
    }
}
