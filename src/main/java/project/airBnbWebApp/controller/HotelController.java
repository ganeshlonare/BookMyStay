package project.airBnbWebApp.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import project.airBnbWebApp.dto.HotelDto;
import project.airBnbWebApp.service.HotelService;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/admin/hotel_manager")
public class HotelController {

    private final HotelService hotelService;

    @PostMapping("/create")
    public HotelDto createHotel(@RequestBody HotelDto hotelDto){
        return hotelService.createHotel(hotelDto);
    }

    @GetMapping("/get/{id}")
    public HotelDto findHotelById(@PathVariable Long id){
        return hotelService.findHotelById(id);
    }
}
