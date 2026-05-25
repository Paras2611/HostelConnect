package com.hostelconnect.service;

import com.hostelconnect.entity.College;
import com.hostelconnect.entity.Listing;
import com.hostelconnect.repository.CollegeRepository;
import com.hostelconnect.repository.ListingRepository;
import lombok.Builder;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AnalyticsService {

    @Autowired
    private ListingRepository listingRepository;

    @Autowired
    private CollegeRepository collegeRepository;

    public static class AnalyticsDTO {
        private int totalUsers;
        private int totalStudents;
        private int totalOwners;
        private int totalListings;
        private List<CollegeStat> listingsPerCollege;
        private double avgRent;

        public AnalyticsDTO(int totalUsers, int totalStudents, int totalOwners, int totalListings,
                List<CollegeStat> listingsPerCollege, double avgRent) {
            this.totalUsers = totalUsers;
            this.totalStudents = totalStudents;
            this.totalOwners = totalOwners;
            this.totalListings = totalListings;
            this.listingsPerCollege = listingsPerCollege;
            this.avgRent = avgRent;
        }

        public int getTotalUsers() {
            return totalUsers;
        }

        public int getTotalStudents() {
            return totalStudents;
        }

        public int getTotalOwners() {
            return totalOwners;
        }

        public int getTotalListings() {
            return totalListings;
        }

        public List<CollegeStat> getListingsPerCollege() {
            return listingsPerCollege;
        }

        public double getAvgRent() {
            return avgRent;
        }
    }

    public static class CollegeStat {
        private String name;
        private int count;

        public CollegeStat(String name, int count) {
            this.name = name;
            this.count = count;
        }

        public String getName() {
            return name;
        }

        public int getCount() {
            return count;
        }
    }

    public AnalyticsDTO getAnalytics() {
        List<Listing> listings = listingRepository.findAll();
        List<College> colleges = collegeRepository.findAll();

        int totalListings = listings.size();

        List<CollegeStat> listingsPerCollege = colleges.stream().map(college -> {
            int count = (int) listings.stream()
                    .filter(l -> l.getCollegeId().equals(college.getId()))
                    .count();
            return new CollegeStat(college.getName(), count);
        }).collect(Collectors.toList());

        double totalRent = listings.stream().mapToDouble(Listing::getRent).sum();
        double avgRent = totalListings > 0 ? Math.round(totalRent / totalListings) : 0;

        // Mocked user stats as per original frontend
        return new AnalyticsDTO(145, 120, 25, totalListings, listingsPerCollege, avgRent);
    }
}
