package com.hostelconnect.controller;

import com.hostelconnect.entity.User;
import com.hostelconnect.service.AnalyticsService;
import com.hostelconnect.service.ListingService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired
    private ListingService listingService;

    @Autowired
    private AnalyticsService analyticsService;

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        // Pass user to view for Navbar
        model.addAttribute("user", user);

        switch (user.getRole()) {
            case "admin":
                model.addAttribute("analytics", analyticsService.getAnalytics());
                return "dashboard-admin";
            case "owner":
                model.addAttribute("listings", listingService.getListingsByOwner(user.getId())); // Owner sees their own
                                                                                                 // listings?
                // Wait, original OwnerDashboard shows:
                // "Your Properties" -> list of properties with delete button.
                // "Post New Property" form.
                // It fetches properties where l.ownerId === user.id
                return "dashboard-owner";
            case "student":
            default:
                model.addAttribute("listings", listingService.getAllListings());
                return "dashboard-student";
        }
    }
}
