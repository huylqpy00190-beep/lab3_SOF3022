package com.poly.lab3.Controller;

import com.poly.lab3.entity.Staff;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
public class StaffController {
    @RequestMapping("/staff/detail")
    public String detail(Model model) {
        Staff staff = Staff.builder()
                .id("user@gmail.com")
                .fullname("nguyễn văn user")
                .level(2) // Cấp bậc Tướng
                .build();
        model.addAttribute("staff", staff);
        return "staff-detail"; // Đường dẫn file html: templates/demo/staff-detail.html
    }

    @RequestMapping("/staff/list")
    public String list(Model model) {
        List<Staff> list = List.of(
                Staff.builder().id("user1@gmail.com").fullname("nguyễn văn user1").level(0).build(),
                Staff.builder().id("user2@gmail.com").fullname("nguyễn văn user2").level(1).build(),
                Staff.builder().id("user3@gmail.com").fullname("nguyễn văn user3").level(2).build(),
                Staff.builder().id("user4@gmail.com").fullname("nguyễn văn user4").level(2).build(),
                Staff.builder().id("user5@gmail.com").fullname("nguyễn văn user5").level(1).build(),
                Staff.builder().id("user6@gmail.com").fullname("nguyễn văn user6").level(0).build()
        );
        model.addAttribute("list", list);
        return "staff-list";
    }

    @RequestMapping("/demo/list-status")
    public String listStatus(Model model) {
        List<Staff> list = List.of(
                Staff.builder().id("user1@gmail.com").fullname("nguyễn văn user1").level(0).build(),
                Staff.builder().id("user2@gmail.com").fullname("nguyễn văn user2").level(1).build(),
                Staff.builder().id("user3@gmail.com").fullname("nguyễn văn user3").level(2).build(),
                Staff.builder().id("user4@gmail.com").fullname("nguyễn văn user4").level(2).build(),
                Staff.builder().id("user5@gmail.com").fullname("nguyễn văn user5").level(1).build(),
                Staff.builder().id("user6@gmail.com").fullname("nguyễn văn user6").level(0).build()
        );
        model.addAttribute("list", list);
        return "list-status";
    }

    @RequestMapping("/demo/list-controls")
    public String listControls(Model model) {
        // Tái sử dụng danh sách nhân viên
        List<Staff> list = List.of(
                Staff.builder().id("user1@gmail.com").fullname("nguyễn văn user1").build(),
                Staff.builder().id("user2@gmail.com").fullname("nguyễn văn user2").build(),
                Staff.builder().id("user3@gmail.com").fullname("nguyễn văn user3").build(),
                Staff.builder().id("user4@gmail.com").fullname("nguyễn văn user4").build(),
                Staff.builder().id("user5@gmail.com").fullname("nguyễn văn user5").build(),
                Staff.builder().id("user6@gmail.com").fullname("nguyễn văn user6").build()
        );
        model.addAttribute("list", list);
        return "list-controls";
    }
}