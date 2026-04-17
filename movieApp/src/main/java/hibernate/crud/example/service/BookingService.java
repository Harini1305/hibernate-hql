package hibernate.crud.example.service;
import hibernate.crud.example.entity.Member;

import org.hibernate.Session;
import org.hibernate.query.Query;

public class BookingService {

    public void bookTicket(Session session, int movieId, int memberId, int t) {
    	Query<Member> q = session.createQuery(
    		    "FROM Member WHERE memberId = :id", Member.class
    		);
    		q.setParameter("id", memberId);

    		Member m = q.uniqueResult();

    		if (m.getMovieId() != 0 && m.getMovieId() != movieId) {
    		    System.out.println("Member already booked another movie");
    		    return;
    		}
        Query q1 = session.createQuery(
                "UPDATE Movie SET seats = seats - :t WHERE movieId = :id"
        );

        q1.setParameter("t", t);
        q1.setParameter("id", movieId);
        q1.executeUpdate();

        Query q2 = session.createQuery(
                "UPDATE Member SET tickets = tickets + :t WHERE memberId = :id"
        );

        q2.setParameter("t", t);
        q2.setParameter("id", memberId);
        q2.executeUpdate();

        System.out.println("Ticket Booked");
    }

    	public void cancelTicket(Session session, int movieId, int memberId, int t) {

    	    Query<Member> check = session.createQuery(
    	        "FROM Member WHERE memberId = :id", Member.class
    	    );
    	    check.setParameter("id", memberId);

    	    Member m = check.uniqueResult();

    	    if (m == null) {
    	        System.out.println("Member Not Found");
    	        return;
    	    }

    	    if (m.getTickets() <= 0) {
    	        System.out.println("No tickets to cancel");
    	        return;
    	    }

    	    if (m.getTickets() < t) {
    	        System.out.println("Cannot cancel more tickets than booked");
    	        return;
    	    }

    	    Query q1 = session.createQuery(
    	        "UPDATE Movie SET seats = seats + :t WHERE movieId = :id"
    	    );
    	    q1.setParameter("t", t);
    	    q1.setParameter("id", movieId);
    	    q1.executeUpdate();

    	    Query q2 = session.createQuery(
    	        "UPDATE Member SET tickets = tickets - :t WHERE memberId = :id"
    	    );
    	    q2.setParameter("t", t);
    	    q2.setParameter("id", memberId);
    	    q2.executeUpdate();

    	    Query fix = session.createQuery(
    	        "UPDATE Member SET tickets = 0 WHERE tickets < 0"
    	    );
    	    fix.executeUpdate();

    	    System.out.println("Ticket Cancelled");
    	}
    public void showBookingDetails(Session session, int memberId) {

        Query q = session.createQuery(
            "SELECT m.memberName, mv.movieName, m.tickets, mv.price " +
            "FROM Member m, Movie mv " +
            "WHERE m.movieId = mv.movieId AND m.memberId = :id"
        );

        q.setParameter("id", memberId);

        Object[] result = (Object[]) q.uniqueResult();

        if (result != null) {

            String memberName = (String) result[0];
            String movieName = (String) result[1];
            int tickets = (int) result[2];
            double price = (double) result[3];

            System.out.println("Member: " + memberName);
            System.out.println("Movie: " + movieName);
            System.out.println("Tickets: " + tickets);
            System.out.println("Price: " + price);
            System.out.println("Total: " + (tickets * price));

        } else {
            System.out.println("No Booking Found");
        }
    }

    public void totalAmount(Session session, int memberId) {

        Query q = session.createQuery(
                "SELECT m.tickets * mv.price FROM Member m, Movie mv " +
                "WHERE m.movieId = mv.movieId AND m.memberId = :id"
        );

        q.setParameter("id", memberId);

        Object result = q.uniqueResult();

        System.out.println("Total Amount: " + result);
    }
}