package com.example.AvailabilityService.Entity;

import com.example.AvailabilityService.Enums.SlotsStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public class Slots {
    private UUID slotId;
    private SlotsStatus status;
    private UUID appointmentId;
    private LocalDateTime slotStartTime;
    private LocalDateTime slotEndTime;


    public Slots(UUID slotId, SlotsStatus status, LocalDateTime startTime, LocalDateTime slotEndTime)
    {
        this.slotId =slotId;
        this.status = status;
        this.slotStartTime = startTime;
        this.slotEndTime = slotEndTime;
    }

    public UUID getAppointmentId() {
        return appointmentId;
    }

    public LocalDateTime getSlotStartTime() {
        return slotStartTime;
    }

    public void setSlotStartTime(LocalDateTime slotStartTime) {
        this.slotStartTime = slotStartTime;
    }

    public LocalDateTime getSlotEndTime() {
        return slotEndTime;
    }

    public void setSlotEndTime(LocalDateTime slotEndTime) {
        this.slotEndTime = slotEndTime;
    }


    public void setAppointmentId(UUID appointmentId) {
        this.appointmentId = appointmentId;
    }

    public UUID getSlotId() {
        return slotId;
    }

    public void setSlotId(UUID slotId) {
        this.slotId = slotId;
    }

    public SlotsStatus getStatus() {
        return status;
    }

    public void setStatus(SlotsStatus status) {
        this.status = status;
    }

    public void bookSlot()
    {
        //this.appointmentId =appointmentId;
        this.status = SlotsStatus.Booked;
    }

    public void unBookSlot()
    {
        this.status = SlotsStatus.Available;
        this.appointmentId = null;
    }
}
