package com.sanika.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.sanika.entity.product;
import com.sanika.service.productservice;

import jakarta.validation.Valid;

@Controller
public class productcontroller {

    @Autowired
    productservice ps;

    // OPEN UPDATE FORM
    @PostMapping("/update/{id}")
    public String updateForm(@PathVariable int id, Model model) 
    {
        product p1 = ps.getById(id);
        model.addAttribute("product", p1);
        return "updateform";
    }

    // OPEN PRODUCT FORM
    @GetMapping("/productform")
    public String product_form(Model model) 
    {
        product p1 = new product();
        model.addAttribute("product", p1);
        return "productform";
    }

    // SHOW ALL PRODUCTS
    @GetMapping("/products")
    public String allproducts(Model model) 
    {
        List<product> allProducts = ps.getAllProducts();
        model.addAttribute("products", allProducts);
        return "products";
    }

    // SAVE PRODUCT
    @PostMapping("/save")
    public String save(@Valid product p1, BindingResult result, Model model, RedirectAttributes attributes) 
    {
        if(result.hasErrors()) 
        {
            return "productform";
        }

        ps.saveproduct(p1);

        attributes.addFlashAttribute("msg","Product Saved Successfully");

        return "redirect:/products";
    }

}