package com.hostelconnect;

import com.hostelconnect.entity.College;
import com.hostelconnect.entity.Listing;
import com.hostelconnect.repository.CollegeRepository;
import com.hostelconnect.repository.ListingRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initDatabase(CollegeRepository collegeRepo, ListingRepository listingRepo) {
        return args -> {
            // Seed Colleges
            if (collegeRepo.count() == 0) {
                List<College> colleges = Arrays.asList(
                    new College("c1", "Rajarambapu Institute of Technology (RIT)", "Islampur"),
                    new College("c2", "Karmveer Bhaurao Patil College", "Islampur"),
                    new College("c3", "Kusumtai Rajarambapu Patil College", "Islampur"),
                    new College("c4", "Yashwantrao Chavan College", "Islampur"),
                    new College("c5", "Annasaheb Dange College", "Islampur"),
                    new College("c6", "Prakash Medical College", "Islampur"),
                    new College("c7", "Nanasaheb Mahdik College", "Islampur")
                );
                collegeRepo.saveAll(colleges);
            }

            // Seed Listings
            if (listingRepo.count() == 0) {
                List<Listing> listings = Arrays.asList(
                    new Listing("l1", "owner1", "Ramesh Patil", "Sunrise Student Hostel", "c1", 0.5, 3500.0, 
                        Arrays.asList("WiFi", "Hot Water", "Mess"), "Near RIT Main Gate, Rajaramnagar, Islampur", "9876543210", null, System.currentTimeMillis()),
                    
                    new Listing("l2", "owner2", "Suresh Deshmukh", "Green View PG", "c5", 1.2, 4500.0, 
                        Arrays.asList("WiFi", "Parking", "CCTV"), "Near Ashta Naka, Islampur", "9988776655", null, System.currentTimeMillis() - 100000),
                    
                    new Listing("l3", "owner1", "Ramesh Patil", "Budget Stay for Boys", "c2", 0.8, 2500.0, 
                        Arrays.asList("Power Backup"), "Kacheri Road, Near KBP College, Islampur", "9876543210", null, System.currentTimeMillis() - 200000)
                );
                listingRepo.saveAll(listings);
            }
        };
    }
}
