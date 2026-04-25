package entities;

import java.util.ArrayList;
import java.util.List;

public class Screen {
    private int screenId;
    private List<Seat> seats;

    private void initializeSeats(int noOfSeats) {
        this.seats=new ArrayList<>();
        for(int i=0;i<noOfSeats;i++){
            this.seats.add(new Seat());
        }
    }

    public Screen(int screenId, int noOfSeats) {
        this.screenId = screenId;
        initializeSeats(noOfSeats);
    }

    public int getScreenId() {
        return screenId;
    }

    public void setScreenId(int screenId) {
        this.screenId = screenId;
    }

    public List<Seat> getSeats() {
        return seats;
    }

    public void setSeats(List<Seat> seats) {
        this.seats = seats;
    }
}
