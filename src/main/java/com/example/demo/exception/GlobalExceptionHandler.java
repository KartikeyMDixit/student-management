package com.example.demo.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ModelAndView handleIntegrityViolation(DataIntegrityViolationException ex) {

        ModelAndView mv = new ModelAndView("error");

        mv.addObject("message",
                "Operation failed due to database constraint (linked records or invalid data).");

        return mv;
    }

    @ExceptionHandler(Exception.class)
    public ModelAndView handleGeneralException(Exception ex) {

        ModelAndView mv = new ModelAndView("error");

        mv.addObject("message",
                "Something went wrong. Please try again.");

        return mv;
    }
}