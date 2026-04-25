package service;

import entities.Booking;
import entities.SeatStatus;
import entities.Show;
import entities.User;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

public class BookingService {

    public Booking createBooking(String theatreName, User user, Show show, List<Integer> seats) {
        List<Integer> seatIds = new ArrayList<>();
        show.getShowSeats().stream()
                .filter(showSeat -> seats.contains(showSeat.getSeatId())).forEach(showSeat -> {
                    ReentrantLock lock = show.getSeatLocks().get(showSeat.getSeatId());
                    try {
                        lock.lock();
                        showSeat.setStatus(SeatStatus.LOCKED);
                        showSeat.setStatus(SeatStatus.BOOKED);
                        seats.add(showSeat.getSeatId());
                    } finally {
                        lock.unlock();
                    }
                });
        Booking booking = new Booking(user.getUserId(), show.getMovie().getMovieName(),
                show.getStartTime(), theatreName, seatIds);
        return booking;
    }

}
