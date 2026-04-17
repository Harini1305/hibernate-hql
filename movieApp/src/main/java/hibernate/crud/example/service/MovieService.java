package hibernate.crud.example.service;

import org.hibernate.*;
import org.hibernate.query.Query;
import hibernate.crud.example.entity.Movie;

public class MovieService {

	public void addMovie(Session session, int id, String name, double price, int seats) {
	
	    Movie m = new Movie();

	    m.setMovieId(id);
	    m.setMovieName(name);
	    m.setPrice(price);
	    m.setSeats(seats);

	    session.save(m);  

	    System.out.println("Movie Added");
	}

    public void showMovies(Session session) {
        Query<Movie> q = session.createQuery("FROM Movie", Movie.class);
        q.list().forEach(System.out::println);
    }

    public void searchMovie(Session session, int id) {
        Query<Movie> q = session.createQuery(
            "FROM Movie WHERE movieId=:id", Movie.class);
        q.setParameter("id", id);
        System.out.println(q.uniqueResult());

    }

    public void updatePrice(Session session, int id, double price) {
        Query q = session.createQuery(
            "UPDATE Movie SET price=:p WHERE movieId=:id");
        q.setParameter("p", price);
        q.setParameter("id", id);
        q.executeUpdate();
    }

    public void deleteMovie(Session session, int id) {
        Query q = session.createQuery(
            "DELETE FROM Movie WHERE movieId=:id");
        q.setParameter("id", id);
        q.executeUpdate();
    }
}