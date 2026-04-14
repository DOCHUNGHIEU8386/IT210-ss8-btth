package com.example.it210ss8btth.dto;


import com.example.it210ss8btth.annotation.MedCode;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class BookingDto {

    @NotBlank(message = "Tên không được để trống hoặc toàn khoảng trắng")
    private String patientName;

    @Min(value = 0, message = "Tuổi phải >= 0")
    private int age;

    @NotBlank(message = "Mã khoa không được để trống")
    @MedCode
    private String departmentCode;

    // getter + setter
    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDepartmentCode() {
        return departmentCode;
    }

    public void setDepartmentCode(String departmentCode) {
        this.departmentCode = departmentCode;
    }
}