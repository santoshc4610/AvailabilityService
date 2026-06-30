package com.example.AvailabilityService.Service;

import com.example.AvailabilityService.Entity.DailySchedule;
import com.example.AvailabilityService.Entity.Slots;
import com.example.AvailabilityService.Enums.SlotsStatus;
import com.example.AvailabilityService.Exceptions.NoSlotsFoundException;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class AvailabilityService {

        private final Map<DayOfWeek, DailySchedule> weeklySchedule;

        public AvailabilityService(Map<DayOfWeek, DailySchedule> weeklySchedule)
        {
            this.weeklySchedule =weeklySchedule;
        }

        public Slots checkAndBookSlot(LocalDateTime slotDateTime)
        {
            DayOfWeek bookDay = slotDateTime.getDayOfWeek();

            DailySchedule dailySchedule = weeklySchedule.get(bookDay);
            List<Slots> slotList = dailySchedule.getSlots();

           Slots selectedSlot =  slotList.stream().filter(f -> f.getStatus() == SlotsStatus.Available
                    && (
                           (slotDateTime.isAfter(f.getSlotStartTime()) && slotDateTime.isBefore(f.getSlotEndTime()))
                           || slotDateTime.isEqual(f.getSlotStartTime())
                           )
                   )
                    .findFirst().orElseThrow(() -> new NoSlotsFoundException("No Available Slots"));

           selectedSlot.bookSlot();

            return selectedSlot;
        }
    }

