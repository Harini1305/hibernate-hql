package hibernate.crud.example.entity;
import javax.persistence.*;
@Entity
public class Movie {

    @Id
    private int movieId;
    private String movieName;
    private double price;
    private int seats;


    public int getMovieId() {
		return movieId;
	}


	public void setMovieId(int movieId) {
		this.movieId = movieId;
	}


	public String getMovieName() {
		return movieName;
	}


	public void setMovieName(String movieName) {
		this.movieName = movieName;
	}


	public double getPrice() {
		return price;
	}


	public void setPrice(double price) {
		this.price = price;
	}


	public int getSeats() {
		return seats;
	}


	public void setSeats(int seats) {
		this.seats = seats;
	}


	@Override
    public String toString() {
        return movieId + " " + movieName + " " + price + " " + seats;
    }
}