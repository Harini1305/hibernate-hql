package hibernate.crud.example.service;
import org.hibernate.*;
import org.hibernate.query.Query;
import hibernate.crud.example.entity.Member;

public class MemberService {

    	public void addMember(Session session, int id, String name, int movieId, int tickets) {

    	    Member m = new Member();

    	    m.setMemberId(id);
    	    m.setMemberName(name);
    	    m.setMovieId(movieId);
    	    m.setTickets(tickets);

    	    session.save(m); 

    	    System.out.println("Member Added");
    	}

    public void showMembers(Session session) {
        Query<Member> q = session.createQuery("FROM Member", Member.class);
        q.list().forEach(System.out::println);
    }

    public void searchMember(Session session, int id) {
        Query<Member> q = session.createQuery(
            "FROM Member WHERE memberId=:id", Member.class);
        q.setParameter("id", id);
        System.out.println(q.uniqueResult());
    }

    public void deleteMember(Session session, int id) {
        Query q = session.createQuery(
            "DELETE FROM Member WHERE memberId=:id");
        q.setParameter("id", id);
        q.executeUpdate();
    }
}