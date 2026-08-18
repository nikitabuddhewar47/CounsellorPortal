package com.example.service;

import com.example.dto.DashboardResponse;
import com.example.entities.Counsellor;
import com.example.entities.Enquiry;
import com.example.repo.CounsellorRepo;
import com.example.repo.EnquiryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CounsellorServiceImpl implements CounsellerService {


    private CounsellorRepo counsellorRepo;

    private EnquiryRepo enquiryRepo;

    public CounsellorServiceImpl(CounsellorRepo counsellorRepo, EnquiryRepo enquiryRepo){
        this.counsellorRepo = counsellorRepo;
        this.enquiryRepo = enquiryRepo;
    }

    @Override
    public Counsellor login(String email, String pwd) {
        Counsellor counsellor = counsellorRepo.findByEmail(email);
        if (counsellor != null && counsellor.getPwd().equals(pwd)) {
            return counsellor;
        }
        return null;
    }

    @Override
    public boolean register(Counsellor counsellor) {
        Counsellor existingEmail = counsellorRepo.findByEmail(counsellor.getEmail());
        if (existingEmail == null) {
            counsellorRepo.save(counsellor);
            return true;
        }
        return false;
    }

    @Override
    public DashboardResponse getDashboardInfo(Integer counsellor_id) {

        DashboardResponse dashboardResponse = new DashboardResponse();
        List<Enquiry> enqList = enquiryRepo.getEnquiriesByCounsellor(counsellor_id);
        int totalEnq = enqList.size();
        int entrolledEnqs = enqList.stream().filter(e -> e.getStatus().equals("Enrolled"))
                .collect(Collectors.toList())
                .size();

        int lostEnqs = enqList.stream().filter(e -> e.getStatus().equals("Lost"))
                .collect(Collectors.toList())
                .size();

        int openEnqs = enqList.stream().filter(e -> e.getStatus().equals("Open"))
                .collect(Collectors.toList())
                .size();

        dashboardResponse.setTotalEnqs(totalEnq);
        dashboardResponse.setEntrolledEnqs(entrolledEnqs);
        dashboardResponse.setLostEnqs(lostEnqs);
        dashboardResponse.setOpenEnqs(openEnqs);

        return dashboardResponse;
    }

}