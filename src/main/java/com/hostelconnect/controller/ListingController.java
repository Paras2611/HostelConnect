package com.hostelconnect.controller;

import com.hostelconnect.entity.Listing;
import com.hostelconnect.entity.User;
import com.hostelconnect.service.ListingService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/listings")
public class ListingController {

    @Autowired
    private ListingService listingService;

    @PostMapping("/add")
    public String addListing(@ModelAttribute Listing listing,
            @RequestParam("facilitiesList") String facilitiesList, // Taking comma separated string from form
            HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"owner".equals(user.getRole())) {
            return "redirect:/login"; // Security check
        }

        listing.setOwnerId(user.getId());
        listing.setOwnerName(user.getName());

        // Convert comma separated string to List
        if (facilitiesList != null && !facilitiesList.isEmpty()) {
            listing.setFacilities(Arrays.asList(facilitiesList.split("\\s*,\\s*"))); // split by comma and optional
                                                                                     // whitespace
        }

        // College ID handling?
        // The form will likely send a collegeId. Listings need collegeId.

        listingService.addListing(listing);
        return "redirect:/dashboard";
    }

    @PostMapping("/delete/{id}")
    public String deleteListing(@PathVariable String id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"owner".equals(user.getRole())) {
            return "redirect:/login";
        }
        // In a real app we'd check if the listing belongs to the owner.
        // For exact replica of behavior we just delete.
        listingService.deleteListing(id);
        return "redirect:/dashboard";
    }
}
