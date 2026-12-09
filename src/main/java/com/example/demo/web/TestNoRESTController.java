package com.example.demo.web;

import com.example.demo.database.DatabaseImmitator;
import com.example.demo.structures.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class TestNoRESTController {
    @Autowired
    private DatabaseImmitator db;

    @GetMapping("/index")
    public String mainPage(){
        return "index.html";
    }

    @GetMapping("/freemarker/{id}")
    public String exampleFreemarker(@PathVariable Long id, Model model){
        Product product = db.getProduct(id);
        model.addAttribute(product);
        model.addAttribute("Id", id);
        return "example";
    }
}
