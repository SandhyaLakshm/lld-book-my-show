package entities;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

public class Show {
    private int showId;
    private Movie movie;
    private Screen screen;
    private LocalDateTime startTime;
    private List<ShowSeat> showSeats;
    private Map<Integer, ReentrantLock> seatLocks;

    public Show(int showId, Movie movie, Screen screen, LocalDateTime startTime,
                List<Seat> seats, Map<Integer, ReentrantLock> seatLocks) {
        this.showId = showId;
        this.movie = movie;
        this.screen = screen;
        this.startTime = startTime;
        initializeShowSeats();
        initializeLocks();
    }

    private void initializeShowSeats() {
        this.showSeats = new ArrayList<>();
        for (Seat seat : this.screen.getSeats()) {
            this.showSeats.add(new ShowSeat(seat.getSeatId()));
        }
    }

    public Map<Integer, ReentrantLock> getSeatLocks() {
        return seatLocks;
    }

    private void initializeLocks() {
        this.seatLocks = new HashMap<>();
        for (ShowSeat seat : this.showSeats) {
            seatLocks.put(seat.getSeatId(), new ReentrantLock());
        }
    }

    public int getShowId() {
        return showId;
    }

    public void setShowId(int showId) {
        this.showId = showId;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public Screen getScreen() {
        return screen;
    }

    public void setScreen(Screen screen) {
        this.screen = screen;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public List<ShowSeat> getShowSeats() {
        return showSeats;
    }

    public void setShowSeats(List<ShowSeat> showSeats) {
        this.showSeats = showSeats;
    }
}
