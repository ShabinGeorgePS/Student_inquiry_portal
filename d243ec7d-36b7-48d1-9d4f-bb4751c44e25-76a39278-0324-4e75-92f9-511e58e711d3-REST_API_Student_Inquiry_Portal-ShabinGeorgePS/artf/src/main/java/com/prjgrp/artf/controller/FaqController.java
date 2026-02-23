package com.prjgrp.artf.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prjgrp.artf.model.Faq;
import com.prjgrp.artf.service.FaqService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/faqs")
public class FaqController {
    // @Autowired
    // private FaqService faqService;

    // @PostMapping
    // public Faq createFaq(@RequestBody Faq faq){
    //     Faq createdFaq=faqService.createFaq(faq);
    //     return faqService.createFaq(createdFaq);
    // }

    // @GetMapping("/{id}")
    // public Faq getFaqById(@PathVariable Long id){
    //     Faq faq=faqService.getFaqById(id);
    //     return faq;
    // }

    // @GetMapping
    // public List<Faq> getAllFaqs(){
    //     List<Faq> faqs=faqService.getAllFaqs();
    //     return faqs;
    // }

    // @PutMapping("/{id}")
    // public Faq updateFaq(@PathVariable Long id, @RequestBody Faq faq){
    //     Faq updatedFaq=faqService.updateFaq(id, faq);
    //     return faqService.updateFaq(id, updatedFaq);
    // }

    // @DeleteMapping("/{id}")
    // public Faq deleteFaq(@PathVariable Long id){
    //     faqService.deleteFaq(id);
    //     return null;
    // }
}
