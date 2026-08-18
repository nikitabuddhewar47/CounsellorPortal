package com.example.service;

import com.example.dto.DashboardResponse;
import com.example.entities.Counsellor;

public interface CounsellerService {
    public Counsellor login(String email, String pwd);
    public boolean register(Counsellor counsellor);
    public DashboardResponse getDashboardInfo(Integer counsellor_id);
}
