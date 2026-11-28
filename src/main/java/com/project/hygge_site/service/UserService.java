package com.project.hygge_site.service;

import com.project.hygge_site.entity.User;
import com.project.hygge_site.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;

  public UserService(
      UserRepository userRepository,
      PasswordEncoder passwordEncoder
  ){
    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
  }

  //ユーザー登録
  public void registerUser(User user){

    //メールアドレスの重複チェック
    if(userRepository.existsByEmail(user.getEmail())){
      throw  new IllegalArgumentException("このメールアドレスは既に登録されています");
    }

    //パスワードをハッシュ化
    user.setPassword(passwordEncoder.encode(user.getPassword()));

    //DBに保存
    userRepository.save(user);
  }
}
