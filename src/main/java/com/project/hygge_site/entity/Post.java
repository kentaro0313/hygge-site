package com.project.hygge_site.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
}
