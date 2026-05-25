package com.hostelconnect.service;

import com.hostelconnect.entity.Listing;
import com.hostelconnect.repository.ListingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ListingService {

    @Autowired
    private ListingRepository listingRepository;

    public List<Listing> getAllListings() {
        return listingRepository.findAll();
    }

    public List<Listing> getListingsByOwner(String ownerId) {
        return listingRepository.findByOwnerId(ownerId);
    }

    public void addListing(Listing listing) {
        if (listing.getId() == null) {
            listing.setId("l" + System.currentTimeMillis());
        }
        listing.setCreatedAt(System.currentTimeMillis());
        listingRepository.save(listing);
    }

    public void deleteListing(String id) {
        listingRepository.deleteById(id);
    }

    public void updateListing(Listing listing) {
        listingRepository.save(listing);
    }
}
