package com.prjgrp.artf.model;
import jakarta.persistence.*;

import java.util.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    

    public User(long l, String string, String string2) {
        this.id = l;
        this.username = string;
        this.email = string2;
    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique=true, nullable = false)
    private String username;
    @Column( nullable = false)
    private String email;
    @Column(nullable = false)
    private String password;
    // @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    // private List<Faq> faqs;
    // public void addFaq(Faq faq){
    //     faqs.add(faq);
    //     faq.setUser(this);

    // }
}
