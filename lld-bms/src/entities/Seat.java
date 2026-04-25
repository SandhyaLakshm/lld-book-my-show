package entities;

public class Seat {
    private static int counter = 1;
    private int seatId;


    public Seat() {
        this.seatId = counter++;
    }

    public int getSeatId() {
        return seatId;
    }

    public void setSeatId(int seatId) {
        this.seatId = seatId;
    }


    @Override
    public String toString() {
        return "entities.Seat{" +
                "seatId=" + seatId;
    }
}
