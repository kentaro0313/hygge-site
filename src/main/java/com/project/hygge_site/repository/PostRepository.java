package com.project.hygge_site.repository;

import com.project.hygge_site.entity.Post;
import com.project.hygge_site.entity.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {

  Optional<User> findByEmail(String email);

  boolean existsByEmail(String email);
}
