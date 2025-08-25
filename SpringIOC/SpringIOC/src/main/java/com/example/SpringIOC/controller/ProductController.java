package com.example.SpringIOC.controller;

import ch.qos.logback.core.model.Model;
import com.example.SpringIOC.entity.Product;
import com.example.SpringIOC.service.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
@AllArgsConstructor
public class ProductController {

    private ProductService productService;

    // Home Page
    @GetMapping("/")
    public String home() {
        return "index"; // index.html
    }

    // Show Add Product Form
    @GetMapping("/add")
    public String showAddForm(ModelMap model) {
        model.addAttribute("product",new Product());
        return "add-product"; // add-product.html
    }

    // Save Product
    @PostMapping("/add")
    public String saveProduct(@ModelAttribute Product product) {
        productService.saveProduct(product);
        return "redirect:/display";
    }

    // Display Products
    @GetMapping("/display")
    public String displayProducts(ModelMap model) {
        List<Product> products = productService.getAllProducts();
        model.addAttribute("products", products);
        return "display-product"; // display-product.html
    }

}
