package com.example.service;

import com.example.dto.ViewEnqsFilterRequest;
import com.example.entities.Counsellor;
import com.example.entities.Enquiry;
import com.example.repo.CounsellorRepo;
import com.example.repo.EnquiryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class EnquiryServiceImpl implements EnquiryService{

    @Autowired
    private EnquiryRepo enquiryRepo;

    @Autowired
    private CounsellorRepo counsellorRepo;

    @Override
    public boolean addEnquiry(Enquiry enq, Integer counsellor_id) {
        Optional<Counsellor> byId = counsellorRepo.findById(counsellor_id);
        if(byId.isEmpty()){
            return false;
        }
        Counsellor counsellor = byId.get();
        enq.setCounsellor(counsellor);
        enquiryRepo.save(enq);
        return true;
    }

    @Override
    public List<Enquiry> getAllEnquiry(Integer counsellor_id) {
        Optional<Counsellor> byId = counsellorRepo.findById(counsellor_id);
        if (byId.isEmpty()){
            return Collections.emptyList();
        }
        Counsellor counsellor = byId.get();
        List<Enquiry> byCounsellor = enquiryRepo.getEnquiriesByCounsellor(counsellor_id);

        return byCounsellor;
    }

    @Override
    public List<Enquiry> getEnquirywithFilter(ViewEnqsFilterRequest filter, Integer counsellor_id) {
        List<Enquiry> enquiriesByCounsellor = enquiryRepo.getEnquiriesByCounsellor(counsellor_id);

        List<Enquiry> enquiryList = enquiriesByCounsellor.stream().filter(e -> filter.getCourseName() == null
                        || filter.getCourseName().isEmpty()
                        || e.getCourse().equals(filter.getCourseName()))

                .filter(e -> filter.getClassMode() == null
                        || filter.getClassMode().isEmpty()
                        || e.getClassMode().equals(filter.getClassMode()))

                .filter(e -> filter.getEngStatus() == null
                        || filter.getEngStatus().isEmpty()
                        || e.getStatus().equals(filter.getEngStatus()))

                .toList();
        return enquiryList;
    }

    @Override
    public Enquiry getEnquiryById(Integer enq_id) {
        Optional<Enquiry> byId = enquiryRepo.findById(enq_id);
        if(byId.isEmpty()){
            return null;
        }
        return byId.get();
    }
}
