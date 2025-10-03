package project.airBnbWebApp.service;

import project.airBnbWebApp.dto.RoomDto;

import java.util.List;

public interface RoomService {

    RoomDto createRoom(Long hotelId, RoomDto roomDto);
    List<RoomDto> getAllRooms(Long hotelId);
    RoomDto getRoomById(Long roomId);
    void deleteRoomById(Long roomId);

}
