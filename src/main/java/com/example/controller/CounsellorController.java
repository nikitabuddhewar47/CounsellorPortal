package com.example.controller;

import com.example.dto.DashboardResponse;
import com.example.entities.Counsellor;
import com.example.service.CounsellerService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CounsellorController {

    @Autowired
    public CounsellerService counsellerService;

    @GetMapping("/")
    public String index(Model model){
        Counsellor cobj = new Counsellor();
        model.addAttribute("counsellor", cobj);
        return "index";
    }

    @PostMapping("/login")
    public String handleLoginBtn(Counsellor counsellor, HttpServletRequest request,
                        Model model) {

        Counsellor c = counsellerService.login(counsellor.getEmail(), counsellor.getPwd());
        if (c != null) {
            HttpSession session = request.getSession(true);
            session.setAttribute("counsellorId", c.getCounsellor_id());

            return "redirect:/dashboard";
        }
        model.addAttribute("emsg", "invalid credential");
        return "index";
    }

    @GetMapping("/register")
    public String registrationPage(Model model) {
        model.addAttribute("counsellor", new Counsellor());
        return "register";
    }

    @PostMapping("/register")
    public String handleRegister(Counsellor counsellor,
                           Model model) {

        boolean register = counsellerService.register(counsellor);
        if (register) {
            model.addAttribute("smsg", "Registration success..!");
        } else {
            model.addAttribute("emsg", "Email Already exist");
        }

        return "register";
    }

    @GetMapping("/dashboard")
    public String displayDashboard(HttpServletRequest request,
                            Model model){
        HttpSession session = request.getSession(false);
        Integer counsellorId = (Integer) session.getAttribute("counsellorId");

        if (counsellorId == null){
            return "redirect:/";
        }
        DashboardResponse dobj = counsellerService.getDashboardInfo(counsellorId);
        model.addAttribute("dashboardInfo",dobj);
        return "dashboard";
    }

    @GetMapping("/logout")
    public String logout(HttpServletRequest request){
        HttpSession session = request.getSession(false);
        session.invalidate();
        return "redirect:/";

    }

}
