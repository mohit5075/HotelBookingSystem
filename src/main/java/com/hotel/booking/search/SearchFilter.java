package com.hotel.booking.search;

import com.hotel.booking.model.Property;
import com.hotel.booking.model.RoomType;

public interface SearchFilter {

    boolean matches(Property property, RoomType roomType, SearchQuery query);
}
