package com.example.AvailabilityService.Entity;

import java.util.List;

public class DailySchedule {
    List<Slots> slots;
    public DailySchedule(List<Slots> slots)
    {
        this.slots =slots;
    }

    public List<Slots> getSlots() {
        return slots;
    }

    public void setSlots(List<Slots> slots) {
        this.slots = slots;
    }
}
