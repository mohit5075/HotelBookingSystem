package com.hotel.booking.repository;

import com.hotel.booking.model.DateRange;

public interface InventoryRepository {

    boolean tryReserve(String roomTypeId, DateRange stay, int totalRooms);

    void release(String roomTypeId, DateRange stay);

    int availableRooms(String roomTypeId, DateRange stay, int totalRooms);
}
