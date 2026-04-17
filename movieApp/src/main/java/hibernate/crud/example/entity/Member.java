package hibernate.crud.example.entity;

import javax.persistence.*;
@Entity
public class Member {

    @Id
    private int memberId;
    private String memberName;
    private int movieId;
    private int tickets;


    public int getMemberId() {
		return memberId;
	}


	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}


	public String getMemberName() {
		return memberName;
	}


	public void setMemberName(String memberName) {
		this.memberName = memberName;
	}


	public int getMovieId() {
		return movieId;
	}


	public void setMovieId(int movieId) {
		this.movieId = movieId;
	}


	public int getTickets() {
		return tickets;
	}


	public void setTickets(int tickets) {
		this.tickets = tickets;
	}


	@Override
    public String toString() {
        return memberId + " " + memberName + " " + movieId + " " + tickets;
    }
}
