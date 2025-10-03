package project.airBnbWebApp.service;

import project.airBnbWebApp.dto.HotelDto;

public interface HotelService {

    HotelDto createNewHotel(HotelDto hotelDto);
    HotelDto getHotelById(Long hotelId);
    HotelDto updateHotelById(Long hotelId, HotelDto hotelDto);
    Boolean deleteHotelById(Long hotelId);
}
