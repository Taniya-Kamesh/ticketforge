package com.ticketforge.service;

import com.ticketforge.dao.EventDAO;
import com.ticketforge.dao.SeatDAO;
import com.ticketforge.exception.NotFoundException;
import com.ticketforge.model.Seat;
import org.springframework.stereotype.Service;
import com.ticketforge.model.Event;


import java.sql.SQLException;
import java.util.List;

@Service
public class EventService {

    private final EventDAO eventDAO = new EventDAO();
    private final SeatDAO seatDAO = new SeatDAO();

    public List<Event> listEvents() throws SQLException {
        return eventDAO.findAll();
    }

    public List<Seat> listSeats(long eventId) throws NotFoundException, SQLException {
        if (!eventDAO.findById(eventId).isPresent()) {
            throw new NotFoundException("Event " + eventId + " not found");
        }
        return seatDAO.findByEvent(eventId);
    }
}
