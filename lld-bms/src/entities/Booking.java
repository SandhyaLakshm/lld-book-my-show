package entities;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class Booking {
    private String bookingId;
    private String userId;
    private String movieName;
    private LocalDateTime movieTime;
    private String theatreName;
    private int noOfTickets;
    private List<Integer> seatIds;
    private LocalDateTime bookingTime;

    public Booking(String userId, String movieName, LocalDateTime movieTime, String theatreName, List<Integer> seatIds) {
        this.bookingId = UUID.randomUUID().toString();
        this.userId = userId;
        this.movieName = movieName;
        this.movieTime = movieTime;
        this.theatreName = theatreName;
        this.seatIds = seatIds;
        this.noOfTickets = seatIds.size();
        this.bookingTime = LocalDateTime.now();
    }

    public LocalDateTime getBookingTime() {
        return bookingTime;
    }

    public String getBookingId() {
        return bookingId;
    }


    public String getUserId() {
        return userId;
    }


    public String getMovieName() {
        return movieName;
    }


    public LocalDateTime getMovieTime() {
        return movieTime;
    }


    public String getTheatreName() {
        return theatreName;
    }


    public List<Integer> getSeatIds() {
        return seatIds;
    }

}
