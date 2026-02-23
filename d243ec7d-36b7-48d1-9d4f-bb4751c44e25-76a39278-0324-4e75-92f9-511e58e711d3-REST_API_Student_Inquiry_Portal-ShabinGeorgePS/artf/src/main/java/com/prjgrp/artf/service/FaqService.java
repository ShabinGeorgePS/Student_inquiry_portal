package com.prjgrp.artf.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prjgrp.artf.model.Faq;
import com.prjgrp.artf.repository.FaqRepository;

import java.util.*;
@Service
public class FaqService {

     @Autowired
     private FaqRepository faqRepository;
     public Faq createFaq(Faq faq){
        return faqRepository.save(faq);
     }
     public Faq getFaqById(Long id){
        return faqRepository.findById(id).orElse(null);
     }
    public List<Faq> getAllFaqs(){
        return faqRepository.findAll();
    }
    public Faq updateFaq(Long id, Faq updatedFaq){
        Faq faq=getFaqById(id);
        faq.setQuestion(updatedFaq.getQuestion());
        faq.setAnswer(updatedFaq.getAnswer());
        return faqRepository.save(faq);
    }
    public void deleteFaq(Long id){
        Faq faq= getFaqById(id);
        faqRepository.delete(faq);
    }
}
