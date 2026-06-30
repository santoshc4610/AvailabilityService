package com.example.AvailabilityService.config;

import com.example.AvailabilityService.Entity.DailySchedule;
import com.example.AvailabilityService.Entity.Slots;
import com.example.AvailabilityService.Enums.SlotsStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjusters;
import java.util.*;

@Configuration
public class WeekScheduleConfig {

    @Bean
    public Map<DayOfWeek, DailySchedule> WeeklySchedule()
    {
        Map<DayOfWeek, DailySchedule> weekSchedule = new LinkedHashMap<>();
        LocalDate today = LocalDate.now();
        LocalDate weekStartMonday = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));

        for (int i=0;i<7;i++)
        {
            LocalDate nextDay= weekStartMonday.plusDays(i);
            DayOfWeek dayName = nextDay.getDayOfWeek();
            LocalDateTime start = nextDay.atStartOfDay();
            LocalDateTime end = start.plusDays(1);
            List<Slots> slotsList = new ArrayList<>();

            for(LocalDateTime ld = start;ld.isBefore(end); ld = ld.plusMinutes(30))
            {
                SlotsStatus slotsStatus = getSlotStatusByTime(ld);
                slotsList.add(new Slots(UUID.randomUUID(),slotsStatus,ld,ld.plusMinutes(30)));

            }
            DailySchedule dailySchedule = new DailySchedule(slotsList);
            weekSchedule.put(dayName,dailySchedule);
        }
        return weekSchedule;
    }

    public SlotsStatus getSlotStatusByTime(LocalDateTime ld)
    {
     if(ld.getHour()<9 || ld.getHour() > 17)
         return SlotsStatus.UnAvailable;
     else
         return SlotsStatus.Available;
    }
}
