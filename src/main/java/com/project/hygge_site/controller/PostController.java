package com.project.hygge_site.controller;

import com.project.hygge_site.entity.Post;
import com.project.hygge_site.entity.User;
import com.project.hygge_site.repository.UserRepository;
import com.project.hygge_site.service.PostService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.Mapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Controller
public class PostController {

  private final PostService postService;
  private final UserRepository userRepository;

  public PostController(PostService postService, UserRepository userRepository){
    this.postService = postService;
    this.userRepository = userRepository;
  }

  @GetMapping("/")
  public String showMenu(){
    return "menu";
  }

  //投稿画面を表示
  @GetMapping("/post")
  public String showPostPage(Model model) {
    model.addAttribute("posts", postService.getAllPosts());
    return "post";
  }

  //投稿を保存
  @PostMapping("/submit")
  public String submitPost(
      @RequestParam("message") String message,
      @RequestParam(value = "image", required = false)MultipartFile image,
      Authentication authentication) {

    Post post =new Post();
    post.setMessage(message);

    //ログイン中のユーザーのメールアドレスを取得
    String email = authentication.getName();

    //メールアドレスからユーザーを取得
    User user = userRepository.findByEmail(email).orElseThrow(() -> new IllegalStateException("ユーザーが見つかりません"));

    //投稿にユーザーを紐づける
    post.setUser(user);

    if(image != null && !image.isEmpty()){

      try {

        //保存先フォルダ
        Path uploadDir = Paths.get("uploads");

        //ファイルが存在しなければ作成
        Files.createDirectories(uploadDir);

        //ファイル名をランダムに生成
        String fileName = UUID.randomUUID() + "-" + image.getOriginalFilename();

        //保存先のパスを作成
        Path filePath = uploadDir.resolve(fileName);

        //画像を保存
        Files.copy(image.getInputStream(), filePath);

        post.setImageName(fileName);

        System.out.println("画像を保存しました：" + filePath);
      } catch(IOException e){
        e.printStackTrace();
        return "error";
      }
    }

    postService.savePost(post);

    return "redirect:/post";

  }

  @GetMapping("/blog")
  public String showBlogPage() {
    return "blog";
  }

}
