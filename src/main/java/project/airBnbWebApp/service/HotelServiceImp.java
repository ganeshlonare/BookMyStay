package project.airBnbWebApp.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import project.airBnbWebApp.dto.HotelDto;
import project.airBnbWebApp.entity.Hotel;
import project.airBnbWebApp.repository.HotelRepository;

@Service
@RequiredArgsConstructor
@Slf4j
public class HotelServiceImp implements HotelService{

    private final HotelRepository hotelRepository;
    private final ModelMapper modelMapper;

    @Override
    public HotelDto createHotel(HotelDto hotelDto) {
        Hotel hotel = modelMapper.map(hotelDto,Hotel.class);
        log.info("Creating Hotel...");
        hotel = hotelRepository.save(hotel);
        log.info("Created Hotel");
        return modelMapper.map(hotel,HotelDto.class);
    }

    @Override
    public HotelDto findHotelById(Long id) {
        log.info("Finding Hotel by ID");
        Hotel hotel = hotelRepository.findById(id).orElse(null);
        log.info("done");
        return modelMapper.map(hotel,HotelDto.class);
    }
}
