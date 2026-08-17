package com.scm.Entitity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "contacts")
public class Contact {

@Id
private String id;
private String name;
private String email;
private String phoneNumber;
private String address;
private String picture;
@Column(length = 500000)
private String description;
private boolean favorite = false;
private String websiteLink;
private String linkedInLink;
private String cloudinaryImagePublicId;


    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

   

@ManyToOne
@JsonIgnore
private User user;

@OneToMany(mappedBy = "contact", cascade = CascadeType.ALL , fetch = FetchType.EAGER,orphanRemoval = true)
private List<SocialLink> links = new ArrayList<>();



@PrePersist
public void prePersist() {
    if (createdAt == null) {
        createdAt = LocalDateTime.now(); // Automatically set current time
    }


}


}