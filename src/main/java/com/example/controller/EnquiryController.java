package com.example.controller;

import com.example.dto.DashboardResponse;
import com.example.dto.ViewEnqsFilterRequest;
import com.example.entities.Counsellor;
import com.example.entities.Enquiry;
import com.example.service.EnquiryService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class EnquiryController {
    @Autowired
    public EnquiryService enquiryService;

    @GetMapping("/enquiry")
    public String addEnquirypage(Model model){
        Enquiry enquiry = new Enquiry();
        model.addAttribute("enquiry", enquiry);
        return "enquiryForm";
    }

    @GetMapping("/editEnq")
    public String editEnquiry(@RequestParam("enqId") Integer enqId, Model model){

        Enquiry enquiryById = enquiryService.getEnquiryById(enqId);
        model.addAttribute("enquiry", enquiryById);

        return "enquiryForm";
    }

    @PostMapping("/filter-enqs")
    public String filterEnquiries(ViewEnqsFilterRequest viewEnqsFilterRequest, HttpServletRequest request,
                                  Model model){
        HttpSession session = request.getSession(false);
        Integer counsellorId = (Integer) session.getAttribute("counsellorId");
        List<Enquiry> enquirywithFilter = enquiryService.getEnquirywithFilter(viewEnqsFilterRequest, counsellorId);
        model.addAttribute("viewEnqFilter", viewEnqsFilterRequest);
        model.addAttribute("enquiries", enquirywithFilter);
        return "viewEnqPage";

    }

    @PostMapping("/addEnquiry")
    public String addEnquiry(Enquiry enquiry,
                             HttpServletRequest request,
                             Model model) {
        HttpSession session = request.getSession(false);
        Integer counsellorId = (Integer)session.getAttribute("counsellorId");
        boolean isUpdate = enquiry.getEnq_id() != null;
        boolean added = enquiryService.addEnquiry(enquiry, counsellorId);
        if (added) {
            if (isUpdate) {
                model.addAttribute("smsg", "Enquiry updated successfully");
            } else {
                model.addAttribute("smsg", "enquiry added successfully");
            }
        }else{
            model.addAttribute("emsg", "Failed to Add Enquiry");
        }
        return "enquiryForm";
    }

    @GetMapping("/viewEnquiry")
    public String getAllEnquiry(HttpServletRequest request,
                                Model model){
        HttpSession session = request.getSession(false);
        Integer counsellorId = (Integer) session.getAttribute("counsellorId");

        List<Enquiry> allEnquiry = enquiryService.getAllEnquiry(counsellorId);
        model.addAttribute("enquiries", allEnquiry);

        ViewEnqsFilterRequest filterReq = new ViewEnqsFilterRequest();
        model.addAttribute("viewEnqFilter", filterReq);

        return "viewEnqPage";
    }

@GetMapping("/filter-enqs")
    public String getEnquiryWithFilter(ViewEnqsFilterRequest filer,
                                       HttpServletRequest request,
                                       Model model){
        HttpSession session = request.getSession(false);
        Integer counsellorId = (Integer) session.getAttribute("counsellorId");
        List<Enquiry> enquirywithFilter = enquiryService.getEnquirywithFilter(filer,counsellorId);
        model.addAttribute("allEnquries",enquirywithFilter);

        return "viewEnqPage";
    }

    @PostMapping("/edit-enquiry")
    public String getEnquiryById(Enquiry enquiry,
                                 HttpServletRequest request,
                                 Model model){
        HttpSession session = request.getSession(false);
        Counsellor counsellorId = (Counsellor) session.getAttribute("counsellorId");
        enquiry.setCounsellor(counsellorId);
        Enquiry enquiryById = enquiryService.getEnquiryById(enquiry.getEnq_id());

        model.addAttribute("getEnquiryById", enquiryById);
        return "edit-enquiry";
    }
}
