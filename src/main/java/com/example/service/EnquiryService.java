package com.example.service;

import com.example.dto.ViewEnqsFilterRequest;
import com.example.entities.Enquiry;

import java.util.List;

public interface EnquiryService {
    public boolean addEnquiry(Enquiry enq, Integer counsellor_id);
    public List<Enquiry> getAllEnquiry(Integer counsellor_id);
    public List<Enquiry> getEnquirywithFilter(ViewEnqsFilterRequest filter, Integer counsellor_id);
    public Enquiry getEnquiryById(Integer enq_id);
}
