package com.project.hygge_site.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import java.time.LocalDateTime;

@Entity
public class Post {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String message;

  private LocalDateTime createdAt;

  private String imageName;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name= "user_id")
  private User user;

  public Post(){

  }

  @PrePersist
  public void prePersist(){
    createdAt = LocalDateTime.now();
  }

  //getterとsetter
  public String getMessage(){
    return message;
  }

  public void setMessage(String message){
    this.message = message;
    }

  public Long getId(){
    return id;
  }

  public LocalDateTime getCreatedAt(){
    return createdAt;
  }

  public String getImageName(){
    return imageName;
  }

  public void setImageName(String imageName){
    this.imageName = imageName;
  }

  public User getUser(){
    return user;
  }

  public void setUser(User user){
    this.user = user;
  }
}
