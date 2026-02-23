package com.prjgrp.artf.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prjgrp.artf.model.Faq;

@Repository
public interface FaqRepository extends JpaRepository<Faq , Long>{

    
    Long countFaqsByUserId(Long id);
    List<Faq> findFaqsByUserId(Long id);

    List<Faq> findFaqsByQuestionContaining(String string);
    
}
