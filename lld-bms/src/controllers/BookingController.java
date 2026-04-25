package controllers;

import service.BookingService;
import service.SearchService;

public class BookingController {
    private BookingService bookingService;
    private SearchService searchService;

    public BookingController(BookingService bookingService, SearchService searchService) {
        this.bookingService = bookingService;
        this.searchService = searchService;
    }


}
