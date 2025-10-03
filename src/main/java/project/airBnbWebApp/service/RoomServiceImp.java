package project.airBnbWebApp.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import project.airBnbWebApp.dto.HotelDto;
import project.airBnbWebApp.dto.RoomDto;
import project.airBnbWebApp.entity.Hotel;
import project.airBnbWebApp.entity.Room;
import project.airBnbWebApp.exception.ResourceNotFoundException;
import project.airBnbWebApp.repository.HotelRepository;
import project.airBnbWebApp.repository.RoomRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class RoomServiceImp implements RoomService{

    private final RoomRepository roomRepository;
    private final ModelMapper modelMapper;
    private final HotelRepository hotelRepository;

    @Override
    public RoomDto createRoom(Long hotelId, RoomDto roomDto) {
        log.info("Creating the room");
        Hotel hotel = hotelRepository
                .findById(hotelId)
                .orElseThrow(()-> new ResourceNotFoundException("Hotel not found for this room "+ hotelId));
        Room room = modelMapper.map(roomDto, Room.class);
        room.setHotel(hotel);
        room = roomRepository.save(room);
        log.info("Room created Successfully");
        return modelMapper.map(room,RoomDto.class);
    }

    @Override
    public List<RoomDto> getAllRooms(Long hotelId) {
        log.info("Getting all rooms of this hotel");
        Hotel hotel = hotelRepository
                .findById(hotelId)
                .orElseThrow(()-> new ResourceNotFoundException("Hotel not Found"));
        log.info("Rooms Fetched");
        return hotel
                .getRooms()
                .stream()
                .map((room)->modelMapper.map(room, RoomDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public RoomDto getRoomById(Long roomId) {
        log.info("Getting room with id");
        Room room = roomRepository
                .findById(roomId)
                .orElseThrow(()-> new ResourceNotFoundException("Room not Found"));
        return modelMapper.map(room, RoomDto.class);
    }

    @Override
    public void deleteRoomById(Long roomId) {
        log.info("Deleting room");
        boolean exist = roomRepository.existsById(roomId);
        if(!exist) throw new ResourceNotFoundException("Room not Found");
        roomRepository.deleteById(roomId);
        //TODO
    }
}
