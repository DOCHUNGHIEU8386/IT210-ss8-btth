package com.example.it210ss8btth.validator;


import com.example.it210ss8btth.annotation.MedCode;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MedCodeValidator implements ConstraintValidator<MedCode, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {

        if (value == null) {
            return true; // để @NotBlank xử lý
        }

        return value.startsWith("MED_");
    }
}