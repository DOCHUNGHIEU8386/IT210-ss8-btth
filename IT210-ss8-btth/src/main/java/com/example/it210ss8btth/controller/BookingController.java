package com.example.it210ss8btth.controller;


import com.example.it210ss8btth.dto.BookingDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class BookingController {

    @GetMapping("/booking")
    public String showForm(Model model) {
        model.addAttribute("bookingDto", new BookingDto());
        return "booking-form";
    }

    @PostMapping("/booking")
    public String submitForm(
            @Valid @ModelAttribute("bookingDto") BookingDto bookingDto,
            BindingResult bindingResult,   // ⚠️ PHẢI NGAY SAU DTO
            Model model) {

        if (bindingResult.hasErrors()) {
            return "booking-form"; // quay lại form + giữ dữ liệu
        }

        return "success";
    }
}