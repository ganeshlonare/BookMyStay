package project.airBnbWebApp.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import project.airBnbWebApp.dto.HotelDto;
import project.airBnbWebApp.entity.Hotel;
import project.airBnbWebApp.exception.ResourceNotFoundException;
import project.airBnbWebApp.repository.HotelRepository;

@Service
@RequiredArgsConstructor
@Slf4j
public class HotelServiceImp implements HotelService{

    private final HotelRepository hotelRepository;
    private final ModelMapper modelMapper;

    @Override
    public HotelDto createNewHotel(HotelDto hotelDto) {
        Hotel hotel = modelMapper.map(hotelDto,Hotel.class);
        log.info("Creating Hotel...");
        hotel.setActive(false);
        hotel = hotelRepository.save(hotel);
        log.info("Created Hotel");
        return modelMapper.map(hotel,HotelDto.class);
    }

    @Override
    public HotelDto getHotelById(Long hotelId) {
        log.info("Finding Hotel by ID");
        Hotel hotel = hotelRepository
                .findById(hotelId)
                .orElseThrow(()->new ResourceNotFoundException("Hotel not found with id, "+hotelId));
        log.info("Hotels Listed");
        return modelMapper.map(hotel,HotelDto.class);
    }

    @Override
    public HotelDto updateHotelById(Long hotelId, HotelDto hotelDto){
        log.info("Updating Hotel by ID");
        Hotel hotel = hotelRepository
                .findById(hotelId)
                .orElseThrow(()->new ResourceNotFoundException("Hotel not found with id, "+hotelId));

        modelMapper.map(hotelDto,hotel);
        hotel.setId(hotelId);
        hotel = hotelRepository.save(hotel);
        log.info("Hotel Updated");
        return modelMapper.map(hotel, HotelDto.class);
    }

    @Override
    public void deleteHotelById(Long hotelId){
        log.info("Deleting the hotel");
        Boolean isExist= hotelRepository.existsById(hotelId);
        if(!isExist) throw new ResourceNotFoundException("Hotel not found with id, "+hotelId);
        hotelRepository.deleteById(hotelId);

        //TODO: delete the future inventories for this hotel
    }

    @Override
    public void activateHotel(Long hotelId){
        boolean isExist = hotelRepository.existsById(hotelId);
        Hotel hotel = hotelRepository
                .findById(hotelId)
                .orElseThrow(()->new ResourceNotFoundException("Hotel not found with id, "+hotelId));

        hotel.setActive(true);
        hotelRepository.save(hotel);
        //TODO: Create Inventory for all the rooms for this hotel
    }
}
