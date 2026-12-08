package com.example.demo.validators;

import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

/**
 *
 *
 *
 *
 */
public class InventoryValidator implements ConstraintValidator<ValidInventoryParts, Part> {
    @Override
    public void initialize(ValidInventoryParts constraintAnnotation) {
        //ConstraintValidator.super.initialize(constraintAnnotation);
    }

    @Override
    public boolean isValid(Part part, ConstraintValidatorContext constraintValidatorContext) {



        if(part.getInv() > part.getMaxInv())
        {
            constraintValidatorContext.buildConstraintViolationWithTemplate( "Solution: Fix your Inventory, it is greater than the max inventory").addConstraintViolation();
            return false;
        }
        if(part.getInv() < 0)
        {
            constraintValidatorContext.buildConstraintViolationWithTemplate(
                    "Solution: Inventory cannot be negative"
            ).addConstraintViolation();
            return false;
        }

        if(part.getInv() < part.getMinInv())
        {
            constraintValidatorContext.buildConstraintViolationWithTemplate(
                    "Solution: Inventory is less than the minimum allowed"
            ).addConstraintViolation();
            return false;
        }
                return true;
            }
    }

