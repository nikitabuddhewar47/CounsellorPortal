package com.example.repo;


import com.example.entities.Enquiry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EnquiryRepo extends JpaRepository<Enquiry, Integer> {
    @Query(value = "select * from enquiry_tbl where counsellor_id=:counsellor_id", nativeQuery = true)
    public List<Enquiry> getEnquiriesByCounsellor(Integer counsellor_id);
}
