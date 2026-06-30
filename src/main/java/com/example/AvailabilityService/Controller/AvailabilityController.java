package com.example.AvailabilityService.Controller;

import com.example.AvailabilityService.Entity.Slots;
import com.example.AvailabilityService.Service.AvailabilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/availability")
public class AvailabilityController {

    @Autowired
    private AvailabilityService availabilityService;

    @PostMapping("/checkAndBook")
    public Slots checkAndBook(@RequestBody LocalDateTime appointmentTime)
    {
        return availabilityService.checkAndBookSlot(appointmentTime);
    }
}
