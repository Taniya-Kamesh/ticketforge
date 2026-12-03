package com.ticketforge.dto;

import com.ticketforge.model.Seat;

public class SeatResponse {
    private final long id;
    private final String label;
    private final String status;

    public SeatResponse(long id, String label, String status) {
        this.id = id;
        this.label = label;
        this.status = status;
    }

    public static SeatResponse from(Seat seat) {
        return new SeatResponse(seat.getId(), seat.getSeatLabel(), seat.getStatus().name());
    }

    public long getId() { return id; }
    public String getLabel() { return label; }
    public String getStatus() { return status; }
}
