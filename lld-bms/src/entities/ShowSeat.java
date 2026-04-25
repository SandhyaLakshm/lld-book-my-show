package entities;

public class ShowSeat {
    private Integer seatId;
    private SeatStatus status;

    public ShowSeat(Integer seatId) {
        this.seatId = seatId;
        this.status = SeatStatus.AVAILABLE;
    }

    public Integer getSeatId() {
        return seatId;
    }

    public void setSeatId(Integer seatId) {
        this.seatId = seatId;
    }

    public SeatStatus getStatus() {
        return status;
    }

    public void setStatus(SeatStatus status) {
        this.status = status;
    }
}
