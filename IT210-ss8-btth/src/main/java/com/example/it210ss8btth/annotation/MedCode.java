package com.example.it210ss8btth.annotation;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = MedCodeValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface MedCode {

    String message() default "Mã khoa phải bắt đầu bằng MED_";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}