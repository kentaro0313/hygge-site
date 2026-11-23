package com.project.hygge_site.service;

import com.project.hygge_site.entity.Post;
import com.project.hygge_site.repository.PostRepository;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

@Service
public class PostService {

  private final PostRepository postRepository;


  public PostService(PostRepository postRepository){
    this.postRepository = postRepository;
  }

  //投稿を保存する
  public void savePost(Post post){
    postRepository.save(post);
  }

  //投稿一覧を取得する
  public List<Post> getAllPosts(){
    return postRepository.findAll(
        org.springframework.data.domain.Sort.by(Direction.DESC, "createdAt")
    );
  }
}
