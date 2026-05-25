package com.hostelconnect.repository;

import com.hostelconnect.entity.Listing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ListingRepository extends JpaRepository<Listing, String> {
    List<Listing> findByOwnerId(String ownerId);
    List<Listing> findByCollegeId(String collegeId);
}
