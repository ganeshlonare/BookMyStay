package project.airBnbWebApp.service;

import project.airBnbWebApp.dto.HotelDto;

public interface    HotelService {
    HotelDto createHotel(HotelDto hotelDto);
    HotelDto findHotelById(Long id);
}
